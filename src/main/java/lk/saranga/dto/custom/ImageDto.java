package lk.saranga.dto.custom;


import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import lk.saranga.dto.SuperDto;

public class ImageDto implements SuperDto {
    private Image image;
    private String color;
    private ImageView imageView;

    public ImageDto() {
    }

    public ImageDto(Image image, String color) {
        this.image = image;
        this.color = color;
    }

    public ImageDto(Image image, String color, ImageView imageView) {
        this.image = image;
        this.color = color;
        this.imageView = imageView;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public void setImageView(ImageView imageView) {
        this.imageView = imageView;
    }
}
