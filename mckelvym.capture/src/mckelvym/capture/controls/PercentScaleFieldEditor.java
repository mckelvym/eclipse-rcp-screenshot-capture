/**
 * 
 */
package mckelvym.capture.controls;

import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.PlatformUI;
import org.eclipse.wb.swt.SWTResourceManager;

/**
 * Extension of the org.eclipse.jface.preference.ScaleFieldEditor that allows
 * for a text box showing the current value as a percentage to also be
 * displayed.
 * 
 * @author mckelvym
 * 
 */
public class PercentScaleFieldEditor extends
		org.eclipse.jface.preference.ScaleFieldEditor
{

	public PercentScaleFieldEditor(final String name, final String labelText,
			final Composite parent, final int min, final int max,
			final int increment, final int pageIncrement,
			final Boolean showValue)
	{
		super(name, labelText, parent, min, max, increment, pageIncrement);

		if (showValue)
		{
			new Label(parent, SWT.NONE);
			final Text value = new Text(parent, SWT.READ_ONLY | SWT.BORDER
					| SWT.RIGHT);
			value.setBackground(SWTResourceManager.getColor(SWT.COLOR_WHITE));
			final GridData gd = new GridData(SWT.RIGHT, SWT.CENTER, true,
					false, 2, 1);
			gd.widthHint = 40;
			value.setLayoutData(gd);
			value.setText(PlatformUI.getPreferenceStore().getInt(name) + "%");
			scale.addSelectionListener(new SelectionAdapter()
			{

				/*
				 * (non-Javadoc)
				 * @see
				 * org.eclipse.swt.events.SelectionAdapter#widgetSelected(org
				 * .eclipse.swt.events.SelectionEvent)
				 */
				@Override
				public void widgetSelected(final SelectionEvent e)
				{
					value.setText(scale.getSelection() + "%");
				}
			});
		}
	}

}
