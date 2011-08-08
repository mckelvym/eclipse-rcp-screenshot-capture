package mckelvym.capture.app;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.MouseMoveListener;
import org.eclipse.swt.events.PaintEvent;
import org.eclipse.swt.events.PaintListener;
import org.eclipse.swt.graphics.GC;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.wb.swt.SWTResourceManager;

public class CropRegionWindow
{
	/**
	 * Launch the application.
	 * 
	 * @param args
	 */
	public static void main(final String[] args)
	{
		try
		{
			final Display display = Display.getDefault();
			final Rectangle windowDim = display.getBounds();
			final GC gc = new GC(display);
			final Image image = new Image(display, windowDim.width,
					windowDim.height);
			gc.copyArea(image, windowDim.x, windowDim.y);
			gc.dispose();

			final CropRegionWindow window = new CropRegionWindow(image, 0.3f);
			window.open();
		}
		catch (final Exception e)
		{
			e.printStackTrace();
		}
	}

	public final Integer			CROPREGIONWINDOW_INITIAL_HEIGHT;
	public final Integer			CROPREGIONWINDOW_INITIAL_WIDTH;
	static final Logger				logger	= Logger.getLogger(CropRegionWindow.class);
	protected Shell					m_Shell;
	/**
	 * Unscaled image.
	 */
	protected Image					m_SourceImage;
	protected Image					m_ScaledImage;
	protected Display				m_Display;
	/**
	 * Canvas that the image is diplayed on.
	 */
	private Canvas					m_ImageCanvas;
	/**
	 * Mouse down location.
	 */
	protected Point					m_MouseStart;
	/**
	 * Current mouse move location.
	 */
	protected Point					m_MouseHover;
	/**
	 * Mouse up location.
	 */
	protected Point					m_MouseEnd;
	private final List<Listener>	m_CloseListenersToAdd;

	/**
	 * Create a cropping window for the provided image and scaling factor as a
	 * percent of the original display dimensions.
	 * 
	 * @param p_SourceImage
	 *            Source image (unscaled) to use.
	 * @param p_WindowScale
	 *            Value > 0.0 that is to be multiplied by the display size to
	 *            create the initial window size.
	 */
	public CropRegionWindow(final Image p_SourceImage, final Float p_WindowScale)
	{
		if (p_WindowScale <= 0.0f)
		{
			throw new IllegalArgumentException("Scale not allowed to be <= 0.");
		}
		m_Display = Display.getDefault();
		m_SourceImage = p_SourceImage;
		CROPREGIONWINDOW_INITIAL_WIDTH = (int) (m_Display.getBounds().width * p_WindowScale);
		CROPREGIONWINDOW_INITIAL_HEIGHT = (int) (m_Display.getBounds().height * p_WindowScale);
		m_CloseListenersToAdd = new ArrayList<Listener>();
	}

	/**
	 * Attach a listener to the internal shell to listen to close events.
	 * 
	 * @param p_Listener
	 */
	public void addCloseListener(final Listener p_Listener)
	{
		if (m_Shell == null)
		{
			m_CloseListenersToAdd.add(p_Listener);
		}
		else
		{
			m_Shell.addListener(SWT.Close, p_Listener);
		}
	}

	/**
	 * Add listeners to widgets.
	 */
	protected void addListeners()
	{
		addCloseListener(new Listener()
		{
			@Override
			public void handleEvent(final Event e)
			{
				m_SourceImage.dispose();
				if (m_ScaledImage != null)
				{
					m_ScaledImage.dispose();
				}
			}
		});
		for (final Listener listener : m_CloseListenersToAdd)
		{
			addCloseListener(listener);
		}

		/**
		 * Rescale the image when the shell is resized.
		 */
		m_Shell.addListener(SWT.Resize, new Listener()
		{

			@Override
			public void handleEvent(final Event event)
			{
				rescale();
				m_ImageCanvas.notifyListeners(SWT.Paint, null);
			}
		});

		/**
		 * Paint image to canvas and if mouse coordinates are available paint a
		 * rectangle.
		 */
		m_ImageCanvas.addPaintListener(new PaintListener()
		{
			@Override
			public void paintControl(final PaintEvent e)
			{
				rescale();
				final GC gc = new GC(m_ImageCanvas);
				gc.drawImage(m_ScaledImage, 0, 0);
				if (m_MouseStart != null && m_MouseHover != null)
				{
					gc.setForeground(SWTResourceManager.getColor(SWT.COLOR_RED));
					gc.drawRectangle(m_MouseStart.x, m_MouseStart.y,
							m_MouseHover.x - m_MouseStart.x, m_MouseHover.y
									- m_MouseStart.y);
				}
				gc.dispose();
			}
		});

		/**
		 * Update the rectangle corner position based on the mouse location.
		 */
		m_ImageCanvas.addMouseMoveListener(new MouseMoveListener()
		{
			@Override
			public void mouseMove(final MouseEvent e)
			{
				m_MouseHover = new Point(e.x, e.y);
				m_ImageCanvas.notifyListeners(SWT.Paint, null);
			}
		});

		/**
		 * Save the start location for cropping on mouse down. Crop region on
		 * mouse up.
		 */
		m_ImageCanvas.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseDown(final MouseEvent e)
			{
				if (m_MouseStart == null)
				{
					m_MouseStart = new Point(e.x, e.y);
				}
				m_ImageCanvas.notifyListeners(SWT.Paint, null);
			}

			@Override
			public void mouseUp(final MouseEvent e)
			{
				if (m_MouseEnd == null)
				{
					m_MouseEnd = new Point(e.x, e.y);
					saveFromRect(m_MouseStart, m_MouseEnd);
					m_MouseStart = m_MouseEnd = null;
				}
				m_ImageCanvas.notifyListeners(SWT.Paint, null);
			}
		});
	}

	/**
	 * Close the transect window.
	 */
	public void close()
	{
		if (m_Shell != null && !m_Shell.isDisposed())
		{
			m_Shell.close();
		}
	}

	/**
	 * Create contents of the window - a canvas that occupies the entire inner
	 * contents of the shell.
	 */
	protected void createContents()
	{
		m_Shell = new Shell();
		m_Shell.setSize(CROPREGIONWINDOW_INITIAL_WIDTH,
				CROPREGIONWINDOW_INITIAL_HEIGHT);
		m_Shell.setText("Crop Screenshot Region");
		final GridLayout gl_m_Shell = new GridLayout(1, false);
		gl_m_Shell.marginWidth = 0;
		gl_m_Shell.marginHeight = 0;
		m_Shell.setLayout(gl_m_Shell);

		m_ImageCanvas = new Canvas(m_Shell, SWT.NONE);
		m_ImageCanvas.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true,
				true, 1, 1));

		addListeners();
	}

	/**
	 * Open the window.
	 */
	public void open()
	{
		createContents();
		m_Shell.open();
		m_Shell.layout();
		while (!m_Shell.isDisposed())
		{
			if (!m_Display.readAndDispatch())
			{
				m_Display.sleep();
			}
		}
	}

	/**
	 * Rescale the image based on the canvas size.
	 */
	protected void rescale()
	{
		int scaleX = 1;
		int scaleY = 1;
		if (m_ScaledImage == null
				|| !m_ImageCanvas.getSize().equals(
						new Point(m_ScaledImage.getImageData().width,
								m_ScaledImage.getImageData().height)))
		{
			if (m_ImageCanvas.getSize().x > 0 && m_ImageCanvas.getSize().y > 0)
			{
				scaleX = m_ImageCanvas.getSize().x;
				scaleY = m_ImageCanvas.getSize().y;
			}

			if (m_ScaledImage != null)
			{
				m_ScaledImage.dispose();
			}
			m_ScaledImage = new Image(m_Display, m_SourceImage.getImageData()
					.scaledTo(scaleX, scaleY));
		}
	}

	/**
	 * Crop from the source image the region that was clicked on i nthe scaled
	 * image.
	 * 
	 * @param p_Start
	 *            Start mouse crop location in scaled image coordinates.
	 * @param p_End
	 *            End mouse crop location in scaled image coordinates.
	 */
	protected void saveFromRect(final Point p_Start, final Point p_End)
	{
		final double widthRatio = (double) m_SourceImage.getImageData().width
				/ (double) m_ScaledImage.getImageData().width;
		final double heightRatio = (double) m_SourceImage.getImageData().height
				/ (double) m_ScaledImage.getImageData().height;
		int x = p_Start.x < p_End.x ? p_Start.x : p_End.x;
		int y = p_Start.y < p_End.y ? p_Start.y : p_End.y;
		int width = Math.abs(p_End.x - p_Start.x);
		int height = Math.abs(p_End.y - p_Start.y);

		if (width == 0 || height == 0)
		{
			return;
		}

		if (x + width > m_ScaledImage.getImageData().width)
		{
			width = m_ScaledImage.getImageData().width - x;
		}

		if (y + height > m_ScaledImage.getImageData().height)
		{
			height = m_ScaledImage.getImageData().height - y;
		}

		x *= widthRatio;
		y *= heightRatio;
		width *= widthRatio;
		height *= heightRatio;

		final Image croppedImage = new Image(m_Display, width, height);
		final GC gc = new GC(croppedImage);
		gc.drawImage(m_SourceImage, x, y, width, height, 0, 0, width, height);
		gc.dispose();
		RegionCaptureHandler.save(croppedImage);
		croppedImage.dispose();
	}

}
