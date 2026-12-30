package mckelvym.capture;

import org.eclipse.ui.IPageLayout;
import org.eclipse.ui.IPerspectiveFactory;

public class Perspective implements IPerspectiveFactory
{

	/**
	 * The ID of the perspective as specified in the extension.
	 */
	public static final String	ID	= "mckelvym.capture.perspective";

	@Override
	public void createInitialLayout(final IPageLayout p_Layout)
	{
		p_Layout.setEditorAreaVisible(false);
		p_Layout.addStandaloneView(View.ID, false, IPageLayout.LEFT, 1.0f,
				p_Layout.getEditorArea());
		p_Layout.setFixed(true);
	}
}
