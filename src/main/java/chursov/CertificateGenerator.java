package chursov;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CertificateGenerator {
    private static final String TEMPLATE_BASIC_RU_PATH = "src/main/resources/templates/template_basic_ru.png";
    private static final String TEMPLATE_FULL_RU_PATH = "src/main/resources/templates/template_full_ru.png";
    private static final String TEMPLATE_BASIC_EN_PATH = "src/main/resources/templates/template_basic_en.png";
    private static final String TEMPLATE_FULL_EN_PATH = "src/main/resources/templates/template_full_en.png";
    private static final String TEMPLATE_REST_EN_PATH = "src/main/resources/templates/certificate_rest_template.png";
    private static final String TEMPLATE_MEETUP_PART_EN_PATH = "src/main/resources/templates/Certificate exante template.png";
    private static final String OUTPUT_DIR = "certificates";
    private static final int TEXT_X_OFFSET = 0;
    private static final int TEXT_X_POSITION = 50;
    private static final int TEXT_Y_POSITION = 425;
    private static final int FONT_SIZE = 36;
    private static final Color FONT_COLOR = Color.WHITE;
    // Если используешь кастомный шрифт — укажи путь здесь (иначе будет стандартный Arial)
    private static final String CUSTOM_FONT_PATH = "src/main/resources/fonts/RussoOne-Regular.ttf"; // Пример: "src/main/resources/RussoOne-Regular.ttf";

    public static String generateBasicRu(Person person) throws IOException {
        String fullName = person.ru();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate basic ru certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_BASIC_RU_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_basic_ru.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    public static String generateFullRu(Person person) throws IOException {
        String fullName = person.ru();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate full ru certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_FULL_RU_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_full_ru.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    public static String generateBasicEn(Person person) throws IOException {
        String fullName = person.eng();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate basic eng certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_BASIC_EN_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_basic_en.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    public static String generateFullEn(Person person) throws IOException {
        String fullName = person.eng();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate full eng certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_FULL_EN_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_full_en.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    public static String generateRestWorkshopEn(Person person) throws IOException {
        String fullName = person.eng();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate full eng certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_REST_EN_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_rest_en.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    public static String generateMeetupParticipantsEn(Person person) throws IOException {
        String fullName = person.eng();
        if (fullName == null || fullName.isBlank()) {
            System.out.println("Cannot generate full eng certificate for empty fullName");
            return null;
        }
        BufferedImage image = ImageIO.read(new File(TEMPLATE_MEETUP_PART_EN_PATH));
        Graphics2D g2d = image.createGraphics();

        // Включаем сглаживание текста
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Загружаем шрифт
        Font font = getFont();
        g2d.setFont(font);
        g2d.setColor(FONT_COLOR);

        // Текст и центрирование
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(fullName);
        int x = ((image.getWidth() - textWidth) / 2) + TEXT_X_OFFSET;

        // Отрисовка текста
        if (TEXT_X_POSITION != 0) {
            g2d.drawString(fullName, TEXT_X_POSITION, TEXT_Y_POSITION);
        } else {
            g2d.drawString(fullName, x, TEXT_Y_POSITION);
        }
        g2d.dispose();

        // Создание директории и сохранение файла
        File outputDir = new File(OUTPUT_DIR);
        outputDir.mkdirs();

        String outputPath = String.format("%s/%s_meetup_part_en.png", OUTPUT_DIR, fullName);
        ImageIO.write(image, "png", new File(outputPath));

        return outputPath;
    }

    private static Font getFont() {
        try {
            if (CUSTOM_FONT_PATH != null) {
                return Font.createFont(Font.TRUETYPE_FONT, new File(CUSTOM_FONT_PATH)).deriveFont((float) FONT_SIZE);
            }
        } catch (Exception e) {
            System.err.println("Не удалось загрузить кастомный шрифт. Используется системный.");
        }
        return new Font("Arial", Font.BOLD, FONT_SIZE);
    }
}
