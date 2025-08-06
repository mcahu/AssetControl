package com.systop.asset.service;

import java.util.List;

public interface Treeable<T> {
    Long getId();
    Long getParentId();
    List<T> getChildren();
    void setChildren(List<T> children);
}
