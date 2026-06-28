package com.mdprojects.planto

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.ThumbnailUtils
import java.util.*
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.mdprojects.planto.ml.Model
import org.tensorflow.lite.DataType
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer
import java.io.File
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.graphics.Matrix
import androidx.exifinterface.media.ExifInterface

class check : AppCompatActivity() {

    private lateinit var imageView2 : ImageView
    private lateinit var imagecapture : Button
    private lateinit var getimage : Button
    private lateinit var preduct : Button
    private lateinit var bitmap: Bitmap
    private lateinit var result: TextView
    private var imageSize = 224
    private var cameraImageFile: File? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_check)

        window.statusBarColor = ContextCompat.getColor(this, R.color.teal_700)

        val back = findViewById<ImageView>(R.id.backNTN)
        back.setOnClickListener{
            val intent = Intent(this, second::class.java)
            startActivity(intent)
        }

        imageView2 = findViewById(R.id.title_image)
        imagecapture = findViewById(R.id.imagecapter)
        getimage = findViewById(R.id.getimage)
        result= findViewById(R.id.result)


        imagecapture.setOnClickListener {
            if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                cameraImageFile = createImageFile()
                val photoURI = FileProvider.getUriForFile(this, "${packageName}.provider", cameraImageFile!!)
                cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI)
                startActivityForResult(cameraIntent, 3)
            } else {
                requestPermissions(arrayOf(Manifest.permission.CAMERA), 100)
            }
        }

        getimage.setOnClickListener {
            val cameraIntent =
                Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            startActivityForResult(cameraIntent, 1)
        }
    }
    @SuppressLint("SetTextI18n")
    private fun classifyImage(image: Bitmap){
        try {
            val model = Model.newInstance(applicationContext)
// Creates inputs for reference.
            val inputFeature0 =
                TensorBuffer.createFixedSize(intArrayOf(1, 224, 224, 3), DataType.FLOAT32)
            val byteBuffer = ByteBuffer.allocateDirect(4 * imageSize * imageSize * 3)
            byteBuffer.order(ByteOrder.nativeOrder())
            val intValues = IntArray(imageSize * imageSize)
            image.getPixels(intValues, 0, image.width, 0, 0, image.width, image.height)
            var pixel = 0
            for (i in 0 until imageSize) {
                for (j in 0 until imageSize) {
                    val `val` = intValues[pixel++] // RGB
                    byteBuffer.putFloat((`val` shr 16 and 0xFF) * (1f / 1))
                    byteBuffer.putFloat((`val` shr 8 and 0xFF) * (1f / 1))
                    byteBuffer.putFloat((`val` and 0xFF) * (1f / 1))
                }
            }
            inputFeature0.loadBuffer(byteBuffer)
// Runs model inference and gets result.
            val outputs = model.process(inputFeature0)
            val outputFeature0 = outputs.outputFeature0AsTensorBuffer
            val confidences = outputFeature0.floatArray
            //find the index of the class with the biggest confidence.
            var maxPos = 0
            var maxConfidence = 0f
            for (i in confidences.indices) {
                if (confidences[i] > maxConfidence) {
                    maxConfidence = confidences[i]
                    maxPos = i
                }
            }
            val threshold = 0.25f
            if (maxConfidence<threshold){
                result.text="Add Valid Image"
            }
            else {
            val classes = arrayOf(
                "Apple_Apple scab",
                "Apple_Black rot",
                "Apple_Cedar apple rust",
                "Apple_healthy",
                "Blueberry_healthy",
                "Cherry_Powdery mildew",
                "Cherry_healthy",
                "Corn_Cercospora leaf spot",
                "Corn_Common rust",
                "Corn_Northern Leaf Blight",
                "Corn_healthy",
                "Grape_Black rot",
                "Grape_Esca Black Measles",
                "Grape_Leaf blight",
                "Grape_healthy",
                "Orange_Citrus greening",
                "Peach_Bacterial spot",
                "Peach_healthy",
                "Pepper_Bacterial spot",
                "Pepper_healthy",
                "Potato_Early blight",
                "Potato_Late blight",
                "Potato_healthy",
                "Raspberry_healthy",
                "Soybean_healthy",
                "Squash_Powdery mildew",
                "Strawberry_Leaf scorch",
                "Strawberry_healthy",
                "Tomato_Bacterial spot",
                "Tomato_Early blight",
                "Tomato_Late Blight",
                "Tomato_Leaf Mold",
                "Tomato_Septoria Leaf Spot",
                "Tomato_Spider Mites",
                "Tomato_Target Spot",
                "Tomato_Yellow Leaf Curl Virus",
                "Tomato_Mosaic Virus",
                "Tomato_Healthy"
            )
            result.text = classes[maxPos]}
// Releases model resources if no longer used.
            model.close()
        }
        catch (e: Exception){
            result.text = "Enter Valid Image !"
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (resultCode == RESULT_OK) {
            if (requestCode == 3) {
                if (cameraImageFile != null) {
                    val image = BitmapFactory.decodeFile(cameraImageFile!!.absolutePath)
                    val rotatedImage = rotateImageIfRequired(image, cameraImageFile!!.absolutePath)
                    imageView2.setImageBitmap(rotatedImage)
                    val scaledImage = Bitmap.createScaledBitmap(rotatedImage, imageSize, imageSize, false)
                    classifyImage(scaledImage)
                }
            } else if (requestCode == 1) {
                val dat = data!!.data
                val image = MediaStore.Images.Media.getBitmap(this.contentResolver, dat)
                imageView2.setImageBitmap(image)
                val scaledImage = Bitmap.createScaledBitmap(image, imageSize, imageSize, false)
                classifyImage(scaledImage)
            }
        }
        super.onActivityResult(requestCode, resultCode, data)
    }

    private fun rotateImageIfRequired(img: Bitmap, selectedImage: String): Bitmap {
        val ei = ExifInterface(selectedImage)
        val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
        val rotationAngle = when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90
            ExifInterface.ORIENTATION_ROTATE_180 -> 180
            ExifInterface.ORIENTATION_ROTATE_270 -> 270
            else -> 0
        }

        return if (rotationAngle != 0) {
            val matrix = Matrix()
            matrix.setRotate(rotationAngle.toFloat())
            Bitmap.createBitmap(img, 0, 0, img.width, img.height, matrix, true)
        } else {
            img
        }
    }



    private fun rotateImage(source: Bitmap, angle: Float): Bitmap {
        val matrix = Matrix()
        matrix.postRotate(angle)
        return Bitmap.createBitmap(source, 0, 0, source.width, source.height, matrix, true)
    }

    @Throws(IOException::class)
    private fun createImageFile(): File {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile(
            "JPEG_${timeStamp}_", /* prefix */
            ".jpg", /* suffix */
            storageDir /* directory */
        )
    }

}

