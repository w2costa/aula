package com.knight.estoque.modelos;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;

@XmlEnum
@XmlType(name = "formato")
public enum FormatoArquivo {

    @XmlEnumValue("pdf")
    PDF, 
    
    @XmlEnumValue("mobi")
    MOBI, 
    
    @XmlEnumValue("epub")
    EPUB;
}
