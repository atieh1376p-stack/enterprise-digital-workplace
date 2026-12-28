package ir.fava.enterprisedigitalworkplace.jpa;

import lombok.Data;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.*;
import java.lang.reflect.Field;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.*;

@Data
public class FilterEntitySpecification implements Specification {

    private FilterEntity filterEntity;

    public FilterEntitySpecification() {
    }

    public FilterEntitySpecification(FilterEntity filterEntity) {
        this.filterEntity = filterEntity;
    }

    @Override
    public Predicate toPredicate(Root root, CriteriaQuery criteriaQuery, CriteriaBuilder criteriaBuilder) {
        Map<String, Join> joinMap = new HashMap<>();
        return getPredicates(root, criteriaBuilder, getFilterEntity(), joinMap);
    }

    private Predicate getPredicates(Root root, CriteriaBuilder criteriaBuilder, FilterEntity filterEntity, Map<String, Join> joinMap) {

        if (filterEntity.getRules() != null && !filterEntity.getRules().isEmpty()) {
            final List<Predicate> predicates = new ArrayList<>();
            for (FilterEntity rule : filterEntity.getRules()) {
                Predicate temp = getPredicates(root, criteriaBuilder, rule, joinMap);
                if (temp != null) predicates.add(temp);
            }
            if (FilterEntity.CONDITION_AND.equalsIgnoreCase(filterEntity.getCondition()))
                return criteriaBuilder.and(predicates.stream().toArray(Predicate[]::new));
            else return criteriaBuilder.or(predicates.stream().toArray(Predicate[]::new));

        } else if (filterEntity.getFieldName() != null && filterEntity.getOperator() != null) {
            return createPredicate(root, criteriaBuilder, filterEntity, joinMap);
        }
        return null;
    }

    private Field getField(Class baseClass, String fieldName) {
        Field field = null;
        try {
            field = baseClass.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            Class temp = baseClass;
            while (temp.getSuperclass() != null) {
                try {
                    field = temp.getSuperclass().getDeclaredField(fieldName);
                    return field;
                } catch (NoSuchFieldException ew) {
                    temp = temp.getSuperclass();
                }
            }
        }
        return field;
    }

    private Predicate createPredicate(Root root, CriteriaBuilder criteriaBuilder, FilterEntity filterEntity, Map<String, Join> joinMap) {
        try {
            Class baseClass = root.getModel().getBindableJavaType();
            Field field = null;
            String[] fnames = filterEntity.getFieldName().split("\\.");
            field = getField(baseClass, fnames[0]);
            if (field == null)
                return null;

            Join join = null;
            for (int i = 1; i < fnames.length; i++) {
                if (!joinMap.containsKey(fnames[i - 1])) joinMap.put(fnames[i - 1], join == null ? root.join(fnames[i - 1]) : join.join(fnames[i - 1]));
                join = joinMap.get(fnames[i - 1]);
                if (i == fnames.length - 1) break;
            }
            String fname = fnames[Math.max(fnames.length - 1, 0)];
            Path path = join == null ? root.get(fname) : join.get(fname);

            switch (filterEntity.getOperator()) {
                case FilterEntity.FILTER_OPERATOR_EQUAL:
                    return criteriaBuilder.equal(path, filterEntity.getValue());
                case FilterEntity.FILTER_OPERATOR_NOT_EQUAL:
                    return criteriaBuilder.equal(path, filterEntity.getValue()).not();
                case FilterEntity.FILTER_OPERATOR_CONTAINS:
                    return criteriaBuilder.like(path, "%" + filterEntity.getValue() + "%");
                case FilterEntity.FILTER_OPERATOR_DOES_NOT_CONTAIN:
                    return criteriaBuilder.like(path, "%" + filterEntity.getValue() + "%").not();
                case FilterEntity.FILTER_OPERATOR_GREATER_THAN:
                    try {
                        return criteriaBuilder.gt(path, Integer.parseInt(filterEntity.getValue().toString()));
                    } catch (Exception e) {
                        if (filterEntity.getValue() instanceof LocalDateTime)
                            return criteriaBuilder.greaterThan(path, (LocalDateTime) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Date)
                            return criteriaBuilder.greaterThan(path, (Date) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Instant)
                            return criteriaBuilder.greaterThan(path, (Instant) filterEntity.getValue());
                        else return criteriaBuilder.greaterThan(path, filterEntity.getValue().toString());
                    }
                case FilterEntity.FILTER_OPERATOR_GREATER_THAN_OR_EQUAL:
                    try {
                        return criteriaBuilder.ge(path, Integer.parseInt(filterEntity.getValue().toString()));
                    } catch (Exception e) {
                        if (filterEntity.getValue() instanceof LocalDateTime)
                            return criteriaBuilder.greaterThanOrEqualTo(path, (LocalDateTime) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Date)
                            return criteriaBuilder.greaterThanOrEqualTo(path, (Date) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Instant)
                            return criteriaBuilder.greaterThanOrEqualTo(path, (Instant) filterEntity.getValue());
                        else return criteriaBuilder.greaterThanOrEqualTo(path, filterEntity.getValue().toString());
                    }
                case FilterEntity.FILTER_OPERATOR_LESS_THAN:
                    try {
                        return criteriaBuilder.lt(path, Integer.parseInt(filterEntity.getValue().toString()));
                    } catch (Exception e) {
                        if (filterEntity.getValue() instanceof LocalDateTime)
                            return criteriaBuilder.lessThan(path, (LocalDateTime) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Date)
                            return criteriaBuilder.lessThan(path, (Date) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Instant)
                            return criteriaBuilder.lessThan(path, (Instant) filterEntity.getValue());
                        else return criteriaBuilder.lessThan(path, filterEntity.getValue().toString());
                    }
                case FilterEntity.FILTER_OPERATOR_LESS_THAN_OR_EQUAL:
                    try {
                        return criteriaBuilder.le(path, Integer.parseInt(filterEntity.getValue().toString()));
                    } catch (Exception e) {
                        if (filterEntity.getValue() instanceof LocalDateTime)
                            return criteriaBuilder.lessThanOrEqualTo(path, (LocalDateTime) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Date)
                            return criteriaBuilder.lessThanOrEqualTo(path, (Date) filterEntity.getValue());
                        if (filterEntity.getValue() instanceof Instant)
                            return criteriaBuilder.lessThanOrEqualTo(path, (Instant) filterEntity.getValue());
                        else return criteriaBuilder.lessThanOrEqualTo(path, filterEntity.getValue().toString());
                    }
                case FilterEntity.FILTER_OPERATOR_STARTS_WITH:
                    return criteriaBuilder.like(path, filterEntity.getValue() + "%");
                case FilterEntity.FILTER_OPERATOR_ENDS_WITH:
                    return criteriaBuilder.like(path, "%" + filterEntity.getValue());
                case FilterEntity.FILTER_OPERATOR_NULL:
                    return criteriaBuilder.isNull(path);
                case FilterEntity.FILTER_OPERATOR_NOT_NULL:
                    return criteriaBuilder.isNull(path).not();
                case FilterEntity.FILTER_OPERATOR_EMPTY:
                    return criteriaBuilder.isEmpty(path);
                case FilterEntity.FILTER_OPERATOR_NOT_EMPTY:
                    return criteriaBuilder.isEmpty(path).not();
                case FilterEntity.FILTER_OPERATOR_IN:
                    if (filterEntity.getValue() == null) return criteriaBuilder.isTrue(criteriaBuilder.literal(false));
                    Collection list = (Collection) filterEntity.getValue();
                    return list.isEmpty() ? criteriaBuilder.isTrue(criteriaBuilder.literal(false)) : path.in(list);
                case FilterEntity.FILTER_OPERATOR_NOT_IN:
                    if (filterEntity.getValue() == null) return criteriaBuilder.isTrue(criteriaBuilder.literal(false));
                    list = (Collection) filterEntity.getValue();
                    return list.isEmpty() ? criteriaBuilder.isTrue(criteriaBuilder.literal(true)) : path.in(list).not();
                case FilterEntity.FILTER_OPERATOR_ARRAY_CONTAINS:
                    return criteriaBuilder.isNull(criteriaBuilder.function("array_position", Integer.class, path, criteriaBuilder.literal(filterEntity.getValue()))).not();
                default:
                    return criteriaBuilder.equal(path, filterEntity.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
