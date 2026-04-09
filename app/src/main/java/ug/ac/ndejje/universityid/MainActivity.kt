package ug.ac.ndejje.universityid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.WriterException
import com.google.zxing.common.BitMatrix

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        NduStudentIDCard()
                    }
                }
            }
        }
    }
}

@Composable
fun NduStudentIDCard() {
    val regNumber = "24/2/314/D/054"
    val maroonColor = Color(0xFF701A1A)

    ElevatedCard(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(8.dp),
        modifier = Modifier
            .width(420.dp)
            .height(260.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize().background(Color.White)) {

            // SECTION 1: BACKGROUND MAROON BARS
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(75.dp)
                        .background(maroonColor)
                )
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .background(maroonColor)
                )
            }

            // SECTION 2: BACKGROUND WATERMARKS
            Row(
                modifier = Modifier.fillMaxSize().alpha(0.18f),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ndu_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(170.dp)
                        .offset(x = (-62).dp, y = (-4).dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.ndu_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(170.dp)
                        .offset(x = 50.dp, y = (-10).dp)
                )
            }

            // SECTION 3: CONTENT LAYER
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Area (Logo, Student Photo, Flag)
                Box(modifier = Modifier.fillMaxWidth().height(130.dp)) {
                    Box(
                        modifier = Modifier
                            .padding(start = 20.dp)
                            .width(73.dp)
                            .height(85.dp)
                            .offset(y = 10.dp, x = (-1).dp)
                            .align(Alignment.TopStart),
                        contentAlignment = Alignment.Center
                    ) {
                        CustomCircleCanvas(modifier = Modifier.fillMaxSize())
                        Image(
                            painter = painterResource(id = R.drawable.ndu_logo),
                            contentDescription = "NDU Logo",
                            modifier = Modifier
                                .size(width = 140.dp, height = 160.dp)
                                .offset(x = 1.5.dp),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = maroonColor,
                        modifier = Modifier
                            .size(110.dp)
                            .offset(y = 15.dp)
                            .align(Alignment.TopCenter)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            modifier = Modifier.padding(3.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.image_1),
                                contentDescription = "Student Photo",
                                modifier = Modifier
                                    .padding(3.dp)
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                    }

                    Image(
                        painter = painterResource(id = R.drawable.uganda_flag),
                        contentDescription = "Uganda Flag",
                        modifier = Modifier
                            .padding(end = 20.dp, top = 15.dp)
                            .width(75.dp)
                            .height(50.dp)
                            .align(Alignment.TopEnd),
                        contentScale = ContentScale.FillBounds
                    )
                }

                // Student Identification Details
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    Text(
                        text = "NAMAGANDA SHARIFAH",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        lineHeight = 26.sp
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("Programme: ")
                            }
                            append("Bachelor of Information Technology")
                        },
                        fontSize = 12.sp,
                        color = Color.Black,
                        lineHeight = 13.sp
                    )

                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                append("Registration Number: ")
                            }
                            append(regNumber)
                        },
                        fontSize = 12.sp,
                        color = Color.Black,
                        lineHeight = 13.sp
                    )
                }

                Spacer(modifier = Modifier.weight(0.3f))

                // SECTION 4: FOOTER (Divider, Dates, and Barcode)
                HorizontalDivider(
                    modifier = Modifier.padding(start = 32.dp, end = 32.dp, top = 5.dp, bottom = 3.dp),
                    thickness = 1.dp,
                    color = Color.Black.copy(alpha = 0.3f)
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(bottom = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        Text(
                            text = buildAnnotatedString {
                                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                    append("Date of Issue: ")
                                }
                                append("05/10/2024")
                            },
                            fontSize = 12.sp,
                            color = Color.Black,
                            lineHeight = 12.sp
                        )
                        Text(
                            text = buildAnnotatedString {
                                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                                    append("Expiry Date: ")
                                }
                                append("10/10/2027")
                            },
                            fontSize = 12.sp,
                            color = Color.Black,
                            lineHeight = 12.sp
                        )
                    }

                    Barcode(
                        text = regNumber,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(28.dp)
                            .padding(horizontal = 70.dp)
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun CustomCircleCanvas(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        drawOval(color = Color.White, size = size)
        drawOval(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Black.copy(alpha = 0.12f),
                    Color.Transparent,
                    Color.White.copy(alpha = 0.4f)
                )
            ),
            size = size,
            style = Stroke(width = 3.dp.toPx())
        )
    }
}

@Composable
fun Barcode(
    text: String,
    modifier: Modifier = Modifier,
    barcodeFormat: BarcodeFormat = BarcodeFormat.CODE_128
) {
    val bitMatrix: BitMatrix? = remember(text) {
        try {
            MultiFormatWriter().encode(text, barcodeFormat, 512, 1)
        } catch (_: WriterException) {
            null
        }
    }

    Canvas(modifier = modifier) {
        bitMatrix?.let { matrix ->
            val matrixWidth = matrix.width
            val barWidth = size.width / matrixWidth.toFloat()
            for (i in 0 until matrixWidth) {
                if (matrix.get(i, 0)) {
                    drawRect(
                        color = Color.Black,
                        topLeft = Offset(i.toFloat() * barWidth, 0f),
                        size = Size(barWidth, size.height)
                    )
                }
            }
        }
    }
}
