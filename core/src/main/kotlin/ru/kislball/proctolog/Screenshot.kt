package ru.kislball.proctolog

import java.awt.Rectangle
import java.awt.Robot
import java.awt.Toolkit
import java.awt.image.RenderedImage
import javax.imageio.ImageIO
import kotlin.io.path.createTempFile

class Screenshot {
    private val robot = Robot()
    val rect = Rectangle(Toolkit.getDefaultToolkit().screenSize)
    val imageBuffer: RenderedImage? = robot.createScreenCapture(rect)
    val tempFile = createTempFile("screenshot-", ".png")

    init {
        checkNotNull(imageBuffer)
        ImageIO.write(imageBuffer, "png", tempFile.toFile())
    }
}
