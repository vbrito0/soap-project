package tech.project.soap.utils;

import org.springframework.stereotype.Component;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class ConverterDate {

    public XMLGregorianCalendar converterToXmlCalendar(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }

        String s = DateTimeFormatter.ISO_DATE_TIME.format(localDateTime);

        try {
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(s);
        } catch (DatatypeConfigurationException e) {
            throw new tech.project.soap.exception.DatatypeConfigurationException(e.getMessage());
        }
    }

    public LocalDateTime convertToLocalDateTime(XMLGregorianCalendar xmlGregorianCalendar) {
        if (xmlGregorianCalendar == null) {
            return null;
        }
        return xmlGregorianCalendar.toGregorianCalendar()
                .toZonedDateTime()
                .toLocalDateTime();
    }
}
