package ir.fava.enterprisedigitalworkplace.module.user.service;

import ir.fava.enterprisedigitalworkplace.module.user.dto.TreeViewItem;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;
import java.io.Serializable;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


@Configuration
@ConfigurationProperties(prefix = "actions")
@Data
@Accessors(chain = true)
public class UserAction {

    public static final String ACTION_CONFIRM_BOM_PROCESS = "confirm-bom-process";

    public static final String ACTION_APPROVE_BOM_PROCESS = "approve-bom-process";

    private ActionItem app;

    @PostConstruct
    public void init() {
    }

    public List<TreeViewItem> getActionsTree() {
        TreeViewItem item = (TreeViewItem) new TreeViewItem().setTitle(app.title).setCode("app");
        item.setChildren((List) getItems(app.items));
        return Arrays.asList(item);
    }

    private List<TreeViewItem> getItems(Map<String, ActionItem> items) {
        if (items == null) return null;
        List<TreeViewItem> viewItems = new LinkedList<>();
        items.keySet().forEach(s -> {
            viewItems.add((TreeViewItem) new TreeViewItem().setTitle(items.get(s).getTitle()).setCode(s).setChildren((List) getItems(items.get(s).items)));
        });
        return viewItems;
    }

    @Data
    @NoArgsConstructor
    public static class ActionItem implements Serializable {
        private String title;

        private Map<String, ActionItem> items;
    }
}
