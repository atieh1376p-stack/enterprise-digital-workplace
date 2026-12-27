package ir.fava.enterprisedigitalworkplace.jpa;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

@Data
@Accessors(chain = true)
public class FilterEntity implements Serializable, Cloneable {

    public static final String FILTER_OPERATOR_CONTAINS = "CONTAINS";

    public static final String FILTER_OPERATOR_EQUAL = "EQUAL";

    public static final String FILTER_OPERATOR_DOES_NOT_CONTAIN = "DOES_NOT_CONTAIN";

    public static final String FILTER_OPERATOR_NOT_EQUAL = "DOES_NOT_EQUAL";

    public static final String FILTER_OPERATOR_GREATER_THAN = "GREATER_THAN";

    public static final String FILTER_OPERATOR_GREATER_THAN_OR_EQUAL = "GREATER_THAN_OR_EQUAL";

    public static final String FILTER_OPERATOR_LESS_THAN = "LESS_THAN";

    public static final String FILTER_OPERATOR_LESS_THAN_OR_EQUAL = "LESS_THAN_OR_EQUAL";

    public static final String FILTER_OPERATOR_STARTS_WITH = "STARTS_WITH";

    public static final String FILTER_OPERATOR_ENDS_WITH = "ENDS_WITH";

    public static final String FILTER_OPERATOR_NULL = "NULL";

    public static final String FILTER_OPERATOR_NOT_NULL = "NOT_NULL";

    public static final String FILTER_OPERATOR_EMPTY = "EMPTY";

    public static final String FILTER_OPERATOR_NOT_EMPTY = "NOT_EMPTY";

    public static final String FILTER_OPERATOR_IN = "IN";

    public static final String FILTER_OPERATOR_NOT_IN = "NOT_IN";

    public static final String FILTER_OPERATOR_ARRAY_CONTAINS = "ARRAY_CONTAINS";

    public static final String FILTER_OPERATOR_ARRAY_OVERLAP = "ARRAY_OVERLAP";

    public static final String CONDITION_AND = "AND";

    public static final String CONDITION_OR = "OR";

    private String fieldName;

    /**
     * {@literal
     * 'CONTAINS',
     * 'EQUAL',
     * 'DOES_NOT_CONTAIN',
     * 'DOES_NOT_EQUAL',
     * 'GREATER_THAN',
     * 'GREATER_THAN_OR_EQUAL',
     * 'LESS_THAN',
     * 'LESS_THAN_OR_EQUAL',
     * 'STARTS_WITH',
     * 'ENDS_WITH',
     * 'NULL',
     * 'NOT_NULL',
     * 'EMPTY',
     * 'NOT_EMPTY',
     * 'IN',
     * 'NOT_IN',
     * 'ARRAY_CONTAINS',
     * 'ARRAY_OVERLAP'
     * }
     */
    private String operator;

    private Object value;

    /**
     * {@literal 'AND', 'OR'}
     */
    private String condition;

    private List<FilterEntity> rules = new LinkedList<>();

    public FilterEntity() {
    }

    public FilterEntity(String fieldName, Object value) {
        this.fieldName = fieldName;
        this.value = value;
    }

    public FilterEntity(String fieldName, String operator, Object value) {
        this.fieldName = fieldName;
        this.operator = operator;
        this.value = value;
    }

    public FilterEntity(String condition, List<FilterEntity> rules) {
        this.condition = condition;
        this.rules = new LinkedList<>(rules);
    }

    public FilterEntity(String condition, FilterEntity... rules) {
        this.condition = condition;
        this.rules = new LinkedList<>(Arrays.asList(rules));
    }

    public static FilterEntity and(FilterEntity... rules) {
        return new FilterEntity(FilterEntity.CONDITION_AND, rules);
    }

    public static FilterEntity and(List<FilterEntity> rules) {
        return new FilterEntity(FilterEntity.CONDITION_AND, rules);
    }

    public static FilterEntity or(FilterEntity... rules) {
        return new FilterEntity(FilterEntity.CONDITION_OR, rules);
    }

    public static FilterEntity or(List<FilterEntity> rules) {
        return new FilterEntity(FilterEntity.CONDITION_OR, rules);
    }

    public static FilterEntity contains(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_CONTAINS, value);
    }

    public static FilterEntity notContains(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_DOES_NOT_CONTAIN, value);
    }

    public static FilterEntity equal(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_EQUAL, value);
    }

    public static FilterEntity notEqual(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_NOT_EQUAL, value);
    }

    public static FilterEntity greaterThan(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_GREATER_THAN, value);
    }

    public static FilterEntity greaterThanOrEqual(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_GREATER_THAN_OR_EQUAL, value);
    }

    public static FilterEntity lessThan(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_LESS_THAN, value);
    }

    public static FilterEntity lessThanOrEqual(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_LESS_THAN_OR_EQUAL, value);
    }

    public static FilterEntity startWith(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_STARTS_WITH, value);
    }

    public static FilterEntity endsWith(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_ENDS_WITH, value);
    }

    public static FilterEntity isNull(String fieldName) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_NULL, null);
    }

    public static FilterEntity isNotNull(String fieldName) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_NOT_NULL, null);
    }

    public static FilterEntity isEmpty(String fieldName) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_EMPTY, null);
    }

    public static FilterEntity isNotEmpty(String fieldName) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_NOT_EMPTY, null);
    }

    public static FilterEntity in(String fieldName, Collection value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_IN, value);
    }

    public static FilterEntity notin(String fieldName, List value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_NOT_IN, value);
    }

    public static FilterEntity arrayContains(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_ARRAY_CONTAINS, value);
    }

    public static FilterEntity arrayOverlap(String fieldName, Object value) {
        return new FilterEntity(fieldName, FILTER_OPERATOR_ARRAY_OVERLAP, value);
    }

    public FilterEntity add(FilterEntity filterEntity) {
        this.getRules().add(filterEntity);
        return this;
    }

    @Override
    public FilterEntity clone() {
        return new FilterEntity(getFieldName(), getOperator(), getValue());
    }

    @JsonIgnore
    public FilterEntitySpecification getSpecification() {
        return new FilterEntitySpecification(this);
    }

}
