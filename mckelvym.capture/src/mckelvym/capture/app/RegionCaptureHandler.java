/**
 * 
 */
package mckelvym.capture.app;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import mckelvym.capture.preferences.IExtensionPrefs;

import org.apache.log4j.Logger;
import org.eclipse.core.commands.AbstractHandler;
import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.core.commands.ExecutionException;
import org.eclipse.jface.preference.IPreferenceStore;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.GC;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.ImageLoader;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.ui.PlatformUI;

/**
 * Grabs a screenshot of the entire display and then shows the user a window
 * that allows them to crop out a region for saving.
 * 
 * @author mckelvym
 * 
 */
public class RegionCaptureHandler extends AbstractHandler
{
	public static final String	COMMAND_ID	= "mckelvym.capture.command";
	static final Logger			logger		= Logger.getLogger(RegionCaptureHandler.class);
	static CropRegionWindow		window;

	/**
	 * Save the given image to preference directory with preference prefix and
	 * formatted date string.
	 * 
	 * @param p_Image
	 *            Image to save. It is disposed after save.
	 */
	public static void save(final Image p_Image)
	{
		final IPreferenceStore store = PlatformUI.getPreferenceStore();
		final DateFormat df = new SimpleDateFormat(
				store.getString(IExtensionPrefs.FILE_DATEFORMAT_ID));
		final String name = store.getString(IExtensionPrefs.FILE_PREFIX_ID)
				+ df.format(new java.util.Date());
		try
		{
			final ImageLoader loader = new ImageLoader();
			loader.data = new ImageData[] { p_Image.getImageData() };
			loader.save(store.getString(IExtensionPrefs.SAVE_DIRECTORY_ID)
					+ File.separator + name + IConstants.FILE_EXTENSION,
					SWT.IMAGE_PNG);
			p_Image.dispose();

			Util.setInfoMessage("Saved: " + name + IConstants.FILE_EXTENSION);
		}
		catch (final Exception e)
		{
			e.printStackTrace();
			logger.error(e);
			Util.setErrorMessage("Could not save '" + name
					+ IConstants.FILE_EXTENSION + ".");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * org.eclipse.core.commands.IHandler#execute(org.eclipse.core.commands.
	 * ExecutionEvent)
	 */
	@Override
	public Object execute(final ExecutionEvent event) throws ExecutionException
	{
		/**
		 * Close previous window if it is open.
		 */
		if (window != null)
		{
			window.close();
			window = null;
		}

		/**
		 * Capture entire display region.
		 */
		final Display display = Display.getDefault();
		final Rectangle windowDim = display.getBounds();
		final GC gc = new GC(display);
		final Image image = new Image(display, windowDim.width,
				windowDim.height);
		gc.copyArea(image, windowDim.x, windowDim.y);
		gc.dispose();

		/**
		 * Show cropping window for image.
		 */
		window = new CropRegionWindow(
				image,
				PlatformUI.getPreferenceStore().getFloat(
						IExtensionPrefs.CROPREGIONWINDOW_INITIAL_SCALE_ID) / 100);
		window.addCloseListener(new Listener()
		{

			@Override
			public void handleEvent(final Event event)
			{
				window = null;
			}
		});
		window.open();

		return null;
	}

}
