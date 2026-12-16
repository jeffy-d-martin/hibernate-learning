package converter;

import enums.Stage;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StageConverter implements AttributeConverter<Stage, String> {

    @Override
    public String convertToDatabaseColumn(Stage stage) {

        if (stage == null) {
            return null;
        }

        return switch (stage) {
            case ADULT -> "A";
            case YOUNG -> "Y";
            case OLD -> "O";
        };
    }

    @Override
    public Stage convertToEntityAttribute(String value) {

        if (value == null) {
            return null;
        }

        return switch (value) {
            case "A" -> Stage.ADULT;
            case "Y" -> Stage.YOUNG;
            case "O" -> Stage.OLD;
            default -> throw new IllegalArgumentException(
                    "Unknown stage: " + value
            );
        };
    }
}