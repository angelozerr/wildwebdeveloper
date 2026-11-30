/*******************************************************************************
 * Copyright (c) 2022 Red Hat Inc. and others.
 *
 * This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License 2.0
 * which is available at https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *  Angelo ZERR (Red Hat Inc.) - initial implementation
 *******************************************************************************/
package org.eclipse.wildwebdeveloper.xml.internal.ui.preferences;

import java.util.Arrays;
import java.util.List;

import org.eclipse.jface.dialogs.InputDialog;
import org.eclipse.jface.preference.ListEditor;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.wildwebdeveloper.xml.internal.ui.Messages;

/**
 * List editor to manage a list of XML element names (for instance the
 * "preserve space" or "block elements" formatting settings).
 * <p>
 * The value is stored in the preference store as a single string, with names
 * separated by {@link #SEPARATOR}.
 * </p>
 */
public class ElementNamesFieldEditor extends ListEditor {

	private static final String SEPARATOR = ",";

	private final Composite parent;
	private final String dialogTitle;
	private final String dialogMessage;

	/**
	 * @param name          the preference name
	 * @param labelText     the label displayed above the list
	 * @param parent        the parent composite
	 * @param dialogTitle   the title of the "add element" dialog
	 * @param dialogMessage the message of the "add element" dialog
	 */
	public ElementNamesFieldEditor(String name, String labelText, Composite parent, String dialogTitle,
			String dialogMessage) {
		super(name, labelText, parent);
		this.parent = parent;
		this.dialogTitle = dialogTitle;
		this.dialogMessage = dialogMessage;
	}

	@Override
	protected String createList(String[] items) {
		// Serialize the list items into the stored preference value
		return String.join(SEPARATOR, items);
	}

	@Override
	protected String[] parseString(String stringList) {
		// Deserialize the stored preference value, ignoring blank entries
		return Arrays.stream(stringList.split(SEPARATOR)) //
				.map(String::trim) //
				.filter(s -> !s.isEmpty()) //
				.toArray(String[]::new);
	}

	@Override
	protected String getNewInputObject() {
		List<String> existing = Arrays.asList(getListControl(parent).getItems());
		InputDialog dialog = new InputDialog(getShell(), dialogTitle, dialogMessage, "", value -> {
			String v = value == null ? "" : value.trim();
			// An element name cannot be empty, contain whitespace or the separator
			if (v.isEmpty() || v.contains(SEPARATOR) || v.chars().anyMatch(Character::isWhitespace)) {
				return Messages.ElementNamesFieldEditor_invalid;
			}
			// Reject duplicates
			return existing.contains(v) ? Messages.ElementNamesFieldEditor_duplicate : null;
		});
		// Returning null cancels the addition
		return dialog.open() == Window.OK ? dialog.getValue().trim() : null;
	}
}