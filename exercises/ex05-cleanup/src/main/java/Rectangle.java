/** A rectangle with a width and a height.*/
public class Rectangle {
  private double width;
  private double height;
  /**
   * Creates a rectangle.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }
  /**
   * Returns the area.
   *
   * @return width times height
   */

  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle
   *
   * @param factor the scale factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }
  /**
   * Checks whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle's area is larger
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area())
      return true;
    else
      return false;
  }
}
