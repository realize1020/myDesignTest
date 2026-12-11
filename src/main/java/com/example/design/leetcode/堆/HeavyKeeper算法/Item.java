package com.example.design.leetcode.堆.HeavyKeeper算法;

import lombok.Data;

// Item.java
@Data
public class Item{

    public String key;

    public  int count;
    public Item(String key, int count) {
        this.key = key;
        this.count = count;
    }

    public int count() {
        return count;
    }

    public String key() {
        return key;
    }
}