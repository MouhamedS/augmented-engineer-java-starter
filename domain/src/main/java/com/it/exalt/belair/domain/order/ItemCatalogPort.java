package com.it.exalt.belair.domain.order;

import java.util.List;
import java.util.Map;

public interface ItemCatalogPort {

    Map<String, CatalogItem> findAllByNames(List<String> itemNames);
}
