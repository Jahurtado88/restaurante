package com.adsi.restaurant.service.transformer;

import com.adsi.restaurant.domain.Turn;
import com.adsi.restaurant.service.dto.TurnReportDTO;


public class TurnTransformer {

    public static TurnReportDTO getTurnReportDtoByTurn(Turn turn){
        if(turn == null){
            return null;
        }
        TurnReportDTO dto = new TurnReportDTO();
        dto.setId(turn.getId());
        dto.setName(turn.getName());
        dto.setNameRestaurant(turn.getRestaurant().getName());
        return dto;
    }
}
