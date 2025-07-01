package com.baobab.sdlc.web.dtos;

import com.baobab.sdlc.data.enums.TypeReportEnume;
import lombok.Data;

@Data
public class ReportRequestDto {
    private Long id;
    private String title;
    private String description;
    private int type;
    private Long idResident;
    private String media;
    private String date;

}
