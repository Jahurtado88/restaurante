package com.adsi.restaurant.service;

import com.adsi.restaurant.service.dto.TurnDto;
import net.sf.jasperreports.engine.JasperPrint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.IOException;

public interface TurnService {
    TurnDto create(TurnDto turnDto);
    Page<TurnDto> findAll(Pageable pageable);
    TurnDto findById(Integer id);
    void delete(Integer id);
    JasperPrint reportPDF() throws IOException;
    JasperPrint reportXlsx() throws IOException;
}
