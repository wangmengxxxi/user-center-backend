package com.example.usercenter.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageBean<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = -7307034536012202166L;

    /**
     * 总数
     */
    private Long total;

    /**
     * 数据
     */
    private List<T> data;
}

