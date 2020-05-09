package cn.aleestar.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Record {

    private Integer id;

    private Integer userId;

    private Integer articleId;

    private Integer praised;

    private Integer seen;

}
