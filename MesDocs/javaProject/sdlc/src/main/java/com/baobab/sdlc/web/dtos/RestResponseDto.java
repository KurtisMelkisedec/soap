package com.baobab.sdlc.web.dtos;

import java.util.HashMap;
import java.util.Map;

public class RestResponseDto {
    public static Map<Object,Object> response(
            Object result,
            Object pages,
            Object currentPage,
            Object totalPage,
            Object totalItems,
            Object status
    ){
        Map<Object,Object> model = new HashMap<Object,Object>();

        model.put("result", result);
        model.put("pages", pages);
        model.put("currentPage", currentPage);
        model.put("totalPage", totalPage);
        model.put("totalItems", totalItems);
        model.put("status", status);
        return model;
    }
    public static Map<Object,Object> response(
            Object result,
            Object status
    ){
        Map<Object,Object> model = new HashMap<Object,Object>();

        model.put("result", result);
        model.put("status", status);
        return model;
    }
}
