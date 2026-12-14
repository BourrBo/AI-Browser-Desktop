package com.aibrowser.desktop.document;

import com.aibrowser.desktop.device.DesktopOcrService;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import javax.imageio.ImageIO;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\016\n\002\b\002\n\002\030\002\n\002\030\002\n\002\020\002\n\002\b\005\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\000 \0262\0020\001:\001\026B\033\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005¢\006\004\b\006\020\007J*\020\b\032\0020\t2\006\020\n\032\0020\0052\022\020\013\032\016\022\004\022\0020\r\022\004\022\0020\0160\fH@¢\006\002\020\017J\020\020\020\032\0020\t2\006\020\021\032\0020\tH\002J\034\020\022\032\0020\0162\n\020\023\032\0060\024j\002`\0252\006\020\021\032\0020\tH\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfOcrExtractor;", "", "pageOcr", "Lcom/aibrowser/desktop/document/PdfPageOcr;", "temporaryDirectory", "Ljava/nio/file/Path;", "<init>", "(Lcom/aibrowser/desktop/document/PdfPageOcr;Ljava/nio/file/Path;)V", "extract", "", "pdf", "onProgress", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/document/PdfOcrProgress;", "", "(Ljava/nio/file/Path;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "normalize", "value", "appendBounded", "destination", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfOcrExtractor {
  private final PdfPageOcr pageOcr;
  
  private final Path temporaryDirectory;
  
  private DesktopPdfOcrExtractor(PdfPageOcr paramPdfPageOcr, Path paramPath) {
    this.pageOcr = paramPdfPageOcr;
    this.temporaryDirectory = paramPath;
  }
  
  public final Object extract(Path paramPath, Function1<? super PdfOcrProgress, Unit> paramFunction1, Continuation<? super String> paramContinuation) {
    Files.createDirectories(this.temporaryDirectory, (FileAttribute<?>[])new FileAttribute[0]);
    Closeable closeable = (Closeable)Loader.loadPDF(paramPath.toFile(), IOUtils.createTempFileOnlyStreamCache());
    Function1<? super PdfOcrProgress, Unit> function1 = null;
    try {
      PDDocument pDDocument;
      int i = (pDDocument = (PDDocument)closeable).getNumberOfPages();
      if (!((i > 0) ? ((i < 2001) ? 1 : 0) : 0))
        throw new PdfContextException.InvalidDocument("PDF page count is outside the supported range."); 
      i = Math.min(i, 100);
      PDFRenderer pDFRenderer2;
      PDFRenderer pDFRenderer3;
      (pDFRenderer3 = pDFRenderer2 = new PDFRenderer(pDDocument)).setSubsamplingAllowed(true);
      PDFRenderer pDFRenderer1 = pDFRenderer2;
      StringBuilder stringBuilder = new StringBuilder();
      byte b = 0;
      while (b < i) {
        byte b1 = b;
        JobKt.ensureActive(paramContinuation.getContext());
        ImageType.null  = ImageType.GRAY$66dad4f5;
        float f = 144.0F;
        byte b2 = b1;
        BufferedImage bufferedImage = (null = pDFRenderer1).renderImage(b2, 144.0F / 72.0F, (ImageType));
        Path path = Files.createTempFile(this.temporaryDirectory, "ai-pdf-page-", ".png", (FileAttribute<?>[])new FileAttribute[0]);
        try {
          if (!ImageIO.write(bufferedImage, "png", path.toFile()))
            throw new PdfContextException.InvalidDocument("A scanned PDF page could not be rendered."); 
          Intrinsics.checkNotNull(path);
          String str1 = SequencesKt.joinToString$default(SequencesKt.map(StringsKt.lineSequence(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str1 = this.pageOcr.recognize(path), "\000", "", false, 4, null), "\r\n", "\n", false, 4, null), '\r', '\n', false, 4, null)), DesktopPdfOcrExtractor$normalize$1.INSTANCE), "\n", null, null, 0, null, null, 62, null);
          Regex regex = new Regex("\n{4,}");
          String str2 = "\n\n\n";
          if (!StringsKt.isBlank(str1 = StringsKt.trim(regex.replace(str1, str2)).toString())) {
            String str = ((stringBuilder.length() == 0)) ? "" : ("\n\n--- Page " + b1 + 1 + " ---\n\n");
            appendBounded(stringBuilder, str);
            appendBounded(stringBuilder, str1);
          } 
        } finally {
          bufferedImage.flush();
          Files.deleteIfExists(path);
        } 
        paramFunction1.invoke(new PdfOcrProgress(b1 + 1, i));
        if (stringBuilder.length() < 80000)
          b++; 
      } 
      Intrinsics.checkNotNullExpressionValue(stringBuilder.toString(), "toString(...)");
      return StringsKt.trim(stringBuilder.toString()).toString();
    } catch (Throwable throwable) {
      function1 = paramFunction1 = null;
      throw paramFunction1;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)function1);
    } 
  }
  
  private static void appendBounded(StringBuilder paramStringBuilder, String paramString) {
    int i;
    if ((i = 80000 - paramStringBuilder.length()) <= 0 || ((paramString.length() == 0)))
      return; 
    if ((i = Math.min(paramString.length(), i)) < paramString.length() && i > 0 && Character.isHighSurrogate(paramString.charAt(i - 1)))
      i--; 
    paramStringBuilder.append(paramString, 0, i);
  }
  
  public DesktopPdfOcrExtractor() {
    this(null, null, 3);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\003\n\002\020\007\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\tXT¢\006\002\n\000¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfOcrExtractor$Companion;", "", "<init>", "()V", "MAX_PDF_PAGES", "", "MAX_OCR_PAGES", "MAX_CONTEXT_CHARACTERS", "OCR_DPI", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfOcrExtractor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */