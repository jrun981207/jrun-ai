package com.run.utils;

import com.baomidou.mybatisplus.core.metadata.IPage;
import java.io.Serializable;
import java.util.List;

public class PageUtils<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    private int itemCount;
    private int pageSize;
    private int pageCount;
    private int page;
    private List<T> list;

    public PageUtils(List<T> list, int itemCount, int pageSize, int page) {
        this.list = list;
        this.itemCount = itemCount;
        this.pageSize = pageSize;
        this.page = page;
        this.pageCount = (int)Math.ceil((double)itemCount / (double)pageSize);
    }

    public PageUtils() {
    }

    public PageUtils(IPage<T> page) {
        this.list = page.getRecords();
        this.itemCount = (int)page.getTotal();
        this.pageSize = (int)page.getSize();
        this.page = (int)page.getCurrent();
        this.pageCount = (int)page.getPages();
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getPage() {
        return this.page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public List<T> getList() {
        return this.list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }
}
