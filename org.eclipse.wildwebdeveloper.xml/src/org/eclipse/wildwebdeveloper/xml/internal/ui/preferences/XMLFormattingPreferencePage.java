/*******************************************************************************
 * Copyright (c) 2022,2026 Red Hat Inc. and others.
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

import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_BLOCK_ELEMENTS;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_CLOSING_BRACKET_NEW_LINE;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_EMPTY_ELEMENTS;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_GRAMMAR_AWARE_FORMATTING;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_INSERT_FINAL_NEWLINE;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_JOIN_CDATA_LINES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_JOIN_COMMENT_LINES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_JOIN_CONTENT_LINES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_MAX_LINE_WIDTH;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_MIXED_CONTENT;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_PRESERVED_NEW_LINES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_PRESERVE_ATTRIBUTE_LINE_BREAKS;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_PRESERVE_SPACE;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_SPACE_BEFORE_EMPTY_CLOSE_TAG;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_SPLIT_ATTRIBUTES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_SPLIT_ATTRIBUTES_INDENT_SIZE;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_TRIM_FINAL_NEWLINES;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_TRIM_TRAILING_WHITESPACE;
import static org.eclipse.wildwebdeveloper.xml.internal.ui.preferences.XMLPreferenceServerConstants.XML_PREFERENCES_FORMAT_XSI_SCHEMA_LOCATION_SPLIT;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.preference.BooleanFieldEditor;
import org.eclipse.jface.preference.ComboFieldEditor;
import org.eclipse.jface.preference.FieldEditorPreferencePage;
import org.eclipse.jface.preference.IntegerFieldEditor;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Group;
import org.eclipse.ui.IWorkbench;
import org.eclipse.ui.IWorkbenchPreferencePage;
import org.eclipse.wildwebdeveloper.xml.internal.Activator;
import org.eclipse.wildwebdeveloper.xml.internal.ui.Messages;

/**
 * XML formatting preference page.
 * <p>
 * Settings are organized into groups to make the page easier to scan.
 * </p>
 */
public class XMLFormattingPreferencePage extends FieldEditorPreferencePage implements IWorkbenchPreferencePage {

	public XMLFormattingPreferencePage() {
		super(GRID);
	}

	@Override
	public void createFieldEditors() {
		// ---- General
		Group general = createGroup(Messages.XMLFormattingPreferencePage_group_general);
		addField(new IntegerFieldEditor(XML_PREFERENCES_FORMAT_MAX_LINE_WIDTH.preferenceId,
				Messages.XMLFormattingPreferencePage_format_maxLineWidth, general));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_GRAMMAR_AWARE_FORMATTING.preferenceId,
				Messages.XMLFormattingPreferencePage_format_grammarAwareFormatting, general));

		// ---- Tag elements
		Group tags = createGroup(Messages.XMLFormattingPreferencePage_group_tagElements);
		addField(new ComboFieldEditor(XML_PREFERENCES_FORMAT_EMPTY_ELEMENTS.preferenceId,
				Messages.XMLFormattingPreferencePage_format_emptyElements,
				new String[][] { { Action.removeMnemonics(IDialogConstants.IGNORE_LABEL), "ignore" },
						{ Messages.XMLFormattingPreferencePage_format_emptyElements_collapse, "collapse" },
						{ Messages.XMLFormattingPreferencePage_format_emptyElements_expand, "expand" } },
				tags));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_SPACE_BEFORE_EMPTY_CLOSE_TAG.preferenceId,
				Messages.XMLFormattingPreferencePage_format_spaceBeforeEmptyCloseTag, tags));

		// ---- Attributes
		Group attrs = createGroup(Messages.XMLFormattingPreferencePage_group_attributes);
		addField(new ComboFieldEditor(XML_PREFERENCES_FORMAT_SPLIT_ATTRIBUTES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_splitAttributes,
				new String[][] {
						{ Messages.XMLFormattingPreferencePage_format_splitAttribute_spreserve, "preserve" },
						{ Messages.XMLFormattingPreferencePage_format_splitAttributes_splitNewLine, "splitNewLine" },
						{ Messages.XMLFormattingPreferencePage_format_splitAttributes_alignWithFirstAttr, "alignWithFirstAttr" } },
				attrs));
		addField(new IntegerFieldEditor(XML_PREFERENCES_FORMAT_SPLIT_ATTRIBUTES_INDENT_SIZE.preferenceId,
				Messages.XMLFormattingPreferencePage_format_splitAttributesIndentSize, attrs));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_CLOSING_BRACKET_NEW_LINE.preferenceId,
				Messages.XMLFormattingPreferencePage_format_closingBracketNewLine, attrs));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_PRESERVE_ATTRIBUTE_LINE_BREAKS.preferenceId,
				Messages.XMLFormattingPreferencePage_format_preserveAttributeLineBreaks, attrs));
		addField(new ComboFieldEditor(XML_PREFERENCES_FORMAT_XSI_SCHEMA_LOCATION_SPLIT.preferenceId,
				Messages.XMLFormattingPreferencePage_format_xsiSchemaLocationSplit,
				new String[][] {
						{ Messages.XMLFormattingPreferencePage_format_xsiSchemaLocationSplit_onElement, "onElement" },
						{ Messages.XMLFormattingPreferencePage_format_xsiSchemaLocationSplit_onPair, "onPair" },
						{ Messages.XMLFormattingPreferencePage_format_xsiSchemaLocationSplit_none, "none" } },
				attrs));

		// ---- Text and mixed content
		Group content = createGroup(Messages.XMLFormattingPreferencePage_group_textContent);
		addField(new ComboFieldEditor(XML_PREFERENCES_FORMAT_MIXED_CONTENT.preferenceId,
				Messages.XMLFormattingPreferencePage_format_mixedContent,
				new String[][] {
						{ Action.removeMnemonics(IDialogConstants.IGNORE_LABEL), "ignore" },
						{ Messages.XMLFormattingPreferencePage_format_mixedContent_collapse, "collapse" },
						{ Messages.XMLFormattingPreferencePage_format_mixedContent_reflow, "reflow" },
						{ Messages.XMLFormattingPreferencePage_format_mixedContent_compact, "compact" } },
				content));
		// List editor: the user adds element names one by one
		addField(new ElementNamesFieldEditor(XML_PREFERENCES_FORMAT_BLOCK_ELEMENTS.preferenceId,
				Messages.XMLFormattingPreferencePage_format_blockElements, content,
				Messages.XMLFormattingPreferencePage_blockElements_dialogTitle,
				Messages.XMLFormattingPreferencePage_blockElements_dialogMessage));
		addField(new IntegerFieldEditor(XML_PREFERENCES_FORMAT_PRESERVED_NEW_LINES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_preservedNewlines, content));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_JOIN_CONTENT_LINES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_joinContentLines, content));
		// List editor: elements whose whitespace must be preserved
		addField(new ElementNamesFieldEditor(XML_PREFERENCES_FORMAT_PRESERVE_SPACE.preferenceId,
				Messages.XMLFormattingPreferencePage_format_preserveSpace, content,
				Messages.XMLFormattingPreferencePage_preserveSpace_dialogTitle,
				Messages.XMLFormattingPreferencePage_preserveSpace_dialogMessage));

		// ---- Whitespace and end of file
		Group whitespace = createGroup(Messages.XMLFormattingPreferencePage_group_whitespace);
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_TRIM_TRAILING_WHITESPACE.preferenceId,
				Messages.XMLFormattingPreferencePage_format_trimTrailingWhitespace, whitespace));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_INSERT_FINAL_NEWLINE.preferenceId,
				Messages.XMLFormattingPreferencePage_format_insertFinalNewline, whitespace));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_TRIM_FINAL_NEWLINES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_trimFinalNewlines, whitespace));

		// ---- Comments and CDATA
		Group commentsCdata = createGroup(Messages.XMLFormattingPreferencePage_group_commentsCdata);
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_JOIN_COMMENT_LINES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_joinCommentLines, commentsCdata));
		addField(new BooleanFieldEditor(XML_PREFERENCES_FORMAT_JOIN_CDATA_LINES.preferenceId,
				Messages.XMLFormattingPreferencePage_format_joinCDATALines, commentsCdata));
	}

	/**
	 * Creates a titled group spanning the whole page width. The group uses a
	 * 2-column layout, matching the number of columns computed by the
	 * {@link FieldEditorPreferencePage} for the field editors it contains.
	 *
	 * @param title the group title
	 * @return the created group, to be used as parent of the field editors
	 */
	private Group createGroup(String title) {
		Group group = new Group(getFieldEditorParent(), SWT.NONE);
		group.setText(title);
		group.setLayout(new GridLayout(2, false));
		GridData data = new GridData(SWT.FILL, SWT.TOP, true, false);
		data.horizontalSpan = 2;
		group.setLayoutData(data);
		return group;
	}

	@Override
	public void init(IWorkbench workbench) {
		setPreferenceStore(Activator.getDefault().getPreferenceStore());
	}
}