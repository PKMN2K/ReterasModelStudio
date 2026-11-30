Warning: truncated output (original token count: 68968)
Total output lines: 7247

package com.matrixeater.src;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.KeyboardFocusManager;
import java.awt.Point;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;

import javax.imageio.ImageIO;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;
import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JColorChooser;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.JRootPane;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.TransferHandler;
import javax.swing.WindowConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileFilter;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicComboBoxRenderer;
import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Document;
import javax.swing.text.rtf.RTFEditorKit;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import org.fife.ui.rsyntaxtextarea.RSyntaxTextArea;
import org.fife.ui.rsyntaxtextarea.SyntaxConstants;
import org.fife.ui.rtextarea.RTextScrollPane;
import org.lwjgl.util.vector.Matrix3f;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Quaternion;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;

import com.hiveworkshop.wc3.gui.BLPHandler;
import com.hiveworkshop.wc3.gui.ExceptionPopup;
import com.hiveworkshop.wc3.gui.GUIUtils;
import com.hiveworkshop.wc3.gui.ProgramPreferences;
import com.hiveworkshop.wc3.gui.animedit.ControllableTimeBoundProvider;
import com.hiveworkshop.wc3.gui.animedit.TimeBoundChangeListener;
import com.hiveworkshop.wc3.gui.animedit.TimeBoundChooserPanel;
import com.hiveworkshop.wc3.gui.animedit.TimeEnvironmentImpl;
import com.hiveworkshop.wc3.gui.animedit.TimeSliderPanel;
import com.hiveworkshop.wc3.gui.animedit.TimeSliderTimeListener;
import com.hiveworkshop.wc3.gui.datachooser.DataSourceDescriptor;
import com.hiveworkshop.wc3.gui.icons.RMSIcons;
import com.hiveworkshop.wc3.gui.modeledit.ActiveViewportWatcher;
import com.hiveworkshop.wc3.gui.modeledit.CoordDisplayListener;
import com.hiveworkshop.wc3.gui.modeledit.FaceCreationException;
import com.hiveworkshop.wc3.gui.modeledit.ImportPanel;
import com.hiveworkshop.wc3.gui.modeledit.MaterialListRenderer;
import com.hiveworkshop.wc3.gui.modeledit.ModeButton;
import com.hiveworkshop.wc3.gui.modeledit.ModelPanel;
import com.hiveworkshop.wc3.gui.modeledit.ModelPanelCloseListener;
import com.hiveworkshop.wc3.gui.modeledit.PerspDisplayPanel;
import com.hiveworkshop.wc3.gui.modeledit.ProgramPreferencesPanel;
import com.hiveworkshop.wc3.gui.modeledit.UVPanel;
import com.hiveworkshop.wc3.gui.modeledit.UndoAction;
import com.hiveworkshop.wc3.gui.modeledit.UndoHandler;
import com.hiveworkshop.wc3.gui.modeledit.Viewport;
import com.hiveworkshop.wc3.gui.modeledit.actions.SetModelContentsAction;
import com.hiveworkshop.wc3.gui.modeledit.actions.SpecialDeleteAction;
import com.hiveworkshop.wc3.gui.modeledit.actions.newsys.ModelStructureChangeListener;
import com.hiveworkshop.wc3.gui.modeledit.activity.ActivityDescriptor;
import com.hiveworkshop.wc3.gui.modeledit.activity.ModelEditorChangeActivityListener;
import com.hiveworkshop.wc3.gui.modeledit.activity.ModelEditorMultiManipulatorActivity;
import com.hiveworkshop.wc3.gui.modeledit.activity.ModelEditorViewportActivity;
import com.hiveworkshop.wc3.gui.modeledit.activity.UndoActionListener;
import com.hiveworkshop.wc3.gui.modeledit.creator.CreatorModelingPanel;
import com.hiveworkshop.wc3.gui.modeledit.cutpaste.ViewportTransferHandler;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.ModelEditorManager;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.actions.ModelEditorActionType;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.actions.tools.CopyGeosetVisibilityAction;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.builder.model.ExtendWidgetManipulatorBuilder;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.builder.model.ExtrudeWidgetManipulatorBuilder;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.builder.model.MoverWidgetManipulatorBuilder;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.builder.model.RotatorWidgetManipulatorBuilder;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.builder.model.ScaleWidgetManipulatorBuilder;
import com.hiveworkshop.wc3.gui.modeledit.newstuff.listener.ClonedNodeNamePicker;
import com.hiveworkshop.wc3.gui.modeledit.selection.SelectionItemTypes;
import com.hiveworkshop.wc3.gui.modeledit.selection.SelectionMode;
import com.hiveworkshop.wc3.gui.modeledit.selection.VertexSelectionHelper;
import com.hiveworkshop.wc3.gui.modeledit.toolbar.ToolbarActionButtonType;
import com.hiveworkshop.wc3.gui.modeledit.toolbar.ToolbarButtonGroup;
import com.hiveworkshop.wc3.gui.modeledit.toolbar.ToolbarButtonListener;
import com.hiveworkshop.wc3.gui.modeledit.util.TextureExporter;
import com.hiveworkshop.wc3.gui.modeledit.util.TransferActionListener;
import com.hiveworkshop.wc3.gui.modelviewer.AnimationViewer;
import com.hiveworkshop.wc3.gui.mpqbrowser.BLPPanel;
import com.hiveworkshop.wc3.gui.mpqbrowser.MPQBrowser;
import com.hiveworkshop.wc3.jworldedit.models.BetterUnitEditorModelSelector;
import com.hiveworkshop.wc3.jworldedit.objects.DoodadTabTreeBrowserBuilder;
import com.hiveworkshop.wc3.jworldedit.objects.UnitEditorSettings;
import com.hiveworkshop.wc3.jworldedit.objects.UnitEditorTree;
import com.hiveworkshop.wc3.jworldedit.objects.UnitEditorTreeBrowser;
import com.hiveworkshop.wc3.jworldedit.objects.UnitEditorTreeBrowser.MDLLoadListener;
import com.hiveworkshop.wc3.jworldedit.objects.UnitTabTreeBrowserBuilder;
import com.hiveworkshop.wc3.mdl.AnimFlag;
import com.hiveworkshop.wc3.mdl.Animation;
import com.hiveworkshop.wc3.mdl.Bitmap;
import com.hiveworkshop.wc3.mdl.Bone;
import com.hiveworkshop.wc3.mdl.Camera;
import com.hiveworkshop.wc3.mdl.EditableModel;
import com.hiveworkshop.wc3.mdl.EventObject;
import com.hiveworkshop.wc3.mdl.ExtLog;
import com.hiveworkshop.wc3.mdl.Geoset;
import com.hiveworkshop.wc3.mdl.GeosetAnim;
import com.hiveworkshop.wc3.mdl.GeosetVertex;
import com.hiveworkshop.wc3.mdl.GeosetVertexBoneLink;
import com.hiveworkshop.wc3.mdl.Helper;
import com.hiveworkshop.wc3.mdl.IdObject;
import com.hiveworkshop.wc3.mdl.Layer;
import com.hiveworkshop.wc3.mdl.Material;
import com.hiveworkshop.wc3.mdl.Normal;
import com.hiveworkshop.wc3.mdl.ParticleEmitter2;
import com.hiveworkshop.wc3.mdl.TVertex;
import com.hiveworkshop.wc3.mdl.TimelineContainer;
import com.hiveworkshop.wc3.mdl.Triangle;
import com.hiveworkshop.wc3.mdl.UVLayer;
import com.hiveworkshop.wc3.mdl.Vertex;
import com.hiveworkshop.wc3.mdl.VisibilitySource;
import com.hiveworkshop.wc3.mdl.render3d.RenderModel;
import com.hiveworkshop.wc3.mdl.v2.ModelView;
import com.hiveworkshop.wc3.mdl.v2.ModelViewManager;
import com.hiveworkshop.wc3.mdl.v2.ModelViewStateListener;
import com.hiveworkshop.wc3.mdl.v2.timelines.InterpolationType;
import com.hiveworkshop.wc3.mdx.FaceEffectsChunk.FaceEffect;
import com.hiveworkshop.wc3.mdx.MdxModel;
import com.hiveworkshop.wc3.mdx.MdxUtils;
import com.hiveworkshop.wc3.mpq.MpqCodebase;
import com.hiveworkshop.wc3.resources.Resources;
import com.hiveworkshop.wc3.resources.WEString;
import com.hiveworkshop.wc3.units.DataTable;
import com.hiveworkshop.wc3.units.Element;
import com.hiveworkshop.wc3.units.GameObject;
import com.hiveworkshop.wc3.units.ModelOptionPane;
import com.hiveworkshop.wc3.units.ModelOptionPane.ModelElement;
import com.hiveworkshop.wc3.units.ModelOptionPanel;
import com.hiveworkshop.wc3.units.StandardObjectData;
import com.hiveworkshop.wc3.units.UnitOptionPane;
import com.hiveworkshop.wc3.units.UnitOptionPanel;
import com.hiveworkshop.wc3.units.fields.UnitFields;
import com.hiveworkshop.wc3.units.objectdata.MutableObjectData;
import com.hiveworkshop.wc3.units.objectdata.MutableObjectData.MutableGameObject;
import com.hiveworkshop.wc3.units.objectdata.MutableObjectData.WorldEditorDataType;
import com.hiveworkshop.wc3.units.objectdata.WTSFile;
import com.hiveworkshop.wc3.units.objectdata.War3ID;
import com.hiveworkshop.wc3.units.objectdata.War3ObjectDataChangeset;
import com.hiveworkshop.wc3.user.RecentFetch;
import com.hiveworkshop.wc3.user.RecentFetchType;
import com.hiveworkshop.wc3.user.SaveProfile;
import com.hiveworkshop.wc3.user.WarcraftDataSourceChangeListener;
import com.hiveworkshop.wc3.user.WarcraftDataSourceChangeListener.WarcraftDataSourceChangeNotifier;
import com.hiveworkshop.wc3.util.Callback;
import com.hiveworkshop.wc3.util.IconUtils;
import com.hiveworkshop.wc3.util.ModelUtils;
import com.hiveworkshop.wc3.util.ModelUtils.Mesh;
import com.matrixeater.imp.AnimationTransfer;
import com.matrixeaterhayate.TextureManager;
import com.owens.oobjloader.builder.Build;
import com.owens.oobjloader.parser.Parse;

import de.wc3data.stream.BlizzardDataInputStream;
import de.wc3data.stream.BlizzardDataOutputStream;
import net.infonode.docking.DockingWindow;
import net.infonode.docking.DockingWindowListener;
import net.infonode.docking.FloatingWindow;
import net.infonode.docking.OperationAbortedException;
import net.infonode.docking.RootWindow;
import net.infonode.docking.SplitWindow;
import net.infonode.docking.TabWindow;
import net.infonode.docking.View;
import net.infonode.docking.title.DockingWindowTitleProvider;
import net.infonode.docking.util.StringViewMap;
import net.infonode.tabbedpanel.TabAreaVisiblePolicy;
import net.infonode.tabbedpanel.titledtab.TitledTabBorderSizePolicy;
import net.infonode.tabbedpanel.titledtab.TitledTabSizePolicy;
import net.miginfocom.swing.MigLayout;

/**
 * Write a description of class MainPanel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
/**
 * Write a description of class MainPanel here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MainPanel extends JPanel
		implements ActionListener, UndoHandler, ModelEditorChangeActivityListener, ModelPanelCloseListener {
	JMenuBar menuBar;
	JMenu fileMenu, recentMenu, recentFetchMenu, editMenu, toolsMenu, mirrorSubmenu, tweaksSubmenu, viewMenu,
			importMenu, addMenu, scriptsMenu, windowMenu, addParticle, animationMenu, singleAnimationMenu, aboutMenu,
			fetch;
	JCheckBoxMenuItem mirrorFlip, fetchPortraitsToo, showNormals, textureModels, showVertexModifyControls;
	ArrayList geoItems = new ArrayList();
	JMenuItem newModel, open, fetchUnit, fetchModel, fetchObject, save, close, exit, revert, mergeGeoset, saveAs,
			importButton, importUnit, importGameModel, importGameObject, importFromWorkspace, importButtonS,
			newDirectory, creditsButton, changelogButton, clearRecent, clearRecentFetch, nullmodelButton, selectAll,
			invertSelect, expandSelection, snapNormals, snapVertices, flipAllUVsU, flipAllUVsV, inverseAllUVs, mirrorX,
			mirrorY, mirrorZ, insideOut, insideOutNormals, showMatrices, editUVs, exportTextures, editTextures,
			scaleAnimations, animationViewer, animationController, cameraController, modelingTab, mpqViewer, hiveViewer,
			unitViewer, preferencesWindow, linearizeAnimations, sortBones, simplifyKeyframes, rigButton,
			duplicateSelection, riseFallBirth, animFromFile, animFromUnit, animFromModel, animFromObject, teamColor,
			teamGlow;
	JMenuItem cut, copy, paste;
	List<RecentItem> recentItems = new ArrayList<>();
	List<RecentFetchItem> recentFetchItems = new ArrayList<>();
	UndoMenuItem undo;
	RedoMenuItem redo;

	JMenu viewMode;
	JRadioButtonMenuItem wireframe, solid;
	ButtonGroup viewModes;

	JFileChooser fc, exportTextureDialog;
	FileFilter filter;
	File filterFile;
	ImportPanel importPanel;
	static final ImageIcon POWERED_BY_HIVE = RMSIcons.loadHiveBrowserImageIcon("powered_by_hive.png");
	public static final Image MAIN_PROGRAM_ICON = new ImageIcon(RMSIcons.loadProgramImage("BTNFlyingSheep.png"))
			.getImage();
	protected static final boolean OLDMODE = false;
	boolean loading;
	List<ModelPanel> modelPanels;
	ModelPanel currentModelPanel;
	View frontView, leftView, bottomView, perspectiveView;
	private View timeSliderView;
	private View hackerView;
	private View previewView;
	private View creatorView;
	private View mdlTextView;
	private View animationControllerView;
	private View cameraControllerView;
	JScrollPane geoControl;
	JScrollPane geoControlModelData;
	JTextField[] mouseCoordDisplay = new JTextField[3];
	boolean cheatShift = false;
	boolean cheatAlt = false;
	SaveProfile profile = SaveProfile.get();
	ProgramPreferences prefs = profile.getPreferences();// new
														// ProgramPreferences();

	JToolBar toolbar;

	TimeSliderPanel timeSliderPanel;
	private JButton setKeyframe;
	private JButton setTimeBounds;
	private ModeButton animationModeButton;
	private boolean animationModeState = false;
	private BLPPanel blpPanel;

	private final ActiveViewportWatcher activeViewportWatcher = new ActiveViewportWatcher();

	WarcraftDataSourceChangeNotifier directoryChangeNotifier = new WarcraftDataSourceChangeNotifier();

	public boolean showNormals() {
		return showNormals.isSelected();
	}

	public boolean showVMControls() {
		return showVertexModifyControls.isSelected();
	}

	public boolean textureModels() {
		return textureModels.isSelected();
	}

	public int viewMode() {
		if (wireframe.isSelected()) {
			return 0;
		}
		else if (solid.isSelected()) {
			return 1;
		}
		return -1;
	}

	JMenuItem contextClose, contextCloseAll, contextCloseOthers;
	int contextClickedTab = 0;
	JPopupMenu contextMenu;
	AbstractAction undoAction = new UndoActionImplementation("Undo", this);
	AbstractAction redoAction = new RedoActionImplementation("Redo", this);
	ClonedNodeNamePicker namePicker = new ClonedNodeNamePickerImplementation(this);
	AbstractAction cloneAction = new AbstractAction("CloneSelection") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				try {
					mpanel.getUndoManager().pushAction(
							mpanel.getModelEditorManager().getModelEditor().cloneSelectedComponents(namePicker));
				}
				catch (final Exception exc) {
					ExceptionPopup.display(exc);
				}
			}
			refreshUndo();
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction deleteAction = new AbstractAction("Delete") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				if (animationModeState) {
					timeSliderPanel.deleteSelectedKeyframes();
				}
				else {
					mpanel.getUndoManager()
							.pushAction(mpanel.getModelEditorManager().getModelEditor().deleteSelectedComponents());
				}
			}
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction deleteHotkeyAction = new AbstractAction("Delete") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				if (animationModeState) {
					timeSliderPanel.deleteSelectedKeyframes();
				}
				else {
					// NOTE delete was here
				}
			}
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction cutAction = new AbstractAction("Cut") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				try {
					mpanel.getModelEditorManager();// cut
													// something
													// to
													// clipboard
				}
				catch (final Exception exc) {
					ExceptionPopup.display(exc);
				}
			}
			refreshUndo();
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction copyAction = new AbstractAction("Copy") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				try {
					mpanel.getModelEditorManager();// copy
													// something
													// to
													// clipboard
				}
				catch (final Exception exc) {
					ExceptionPopup.display(exc);
				}
			}
			refreshUndo();
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction pasteAction = new AbstractAction("Paste") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				try {
					mpanel.getModelEditorManager();// paste
													// something
													// from
													// clipboard
				}
				catch (final Exception exc) {
					ExceptionPopup.display(exc);
				}
			}
			refreshUndo();
			repaintSelfAndChildren(mpanel);
		}
	};
	AbstractAction selectAllAction = new AbstractAction("Select All") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().selectAll());
			}
			repaint();
		}
	};
	AbstractAction invertSelectAction = new AbstractAction("Invert Selection") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().invertSelection());
			}
			repaint();
		}
	};
	AbstractAction rigAction = new AbstractAction("Rig") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				boolean valid = false;
				for (final Vertex v : mpanel.getModelEditorManager().getSelectionView().getSelectedVertices()) {
					final int index = mpanel.getModel().getPivots().indexOf(v);
					if (index != -1) {
						if (index < mpanel.getModel().getIdObjects().size()) {
							final IdObject node = mpanel.getModel().getIdObject(index);
							if ((node instanceof Bone) && !(node instanceof Helper)) {
								valid = true;
							}
						}
					}
				}
				if (valid) {
					mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().rig());
				}
				else {
					System.err.println("NOT RIGGING, NOT VALID");
				}
			}
			repaint();
		}
	};
	AbstractAction expandSelectionAction = new AbstractAction("Expand Selection") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().expandSelection());
			}
			repaint();
		}
	};
	AbstractAction snapNormalsAction = new AbstractAction("Snap Normals") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().snapNormals());
			}
			repaint();
		}
	};
	AbstractAction snapVerticesAction = new AbstractAction("Snap Vertices") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager()
						.pushAction(mpanel.getModelEditorManager().getModelEditor().snapSelectedVertices());
			}
			repaint();
		}
	};
	AbstractAction recalcNormalsAction = new AbstractAction("RecalculateNormals") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().recalcNormals());
			}
			repaint();
		}
	};
	AbstractAction recalcExtentsAction = new AbstractAction("RecalculateExtents") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			try {
				final ModelPanel mpanel = currentModelPanel();
				if (mpanel != null) {
					final JPanel messagePanel = new JPanel(new MigLayout());
					messagePanel.add(new JLabel("This will calculate the extents of all model components. Proceed?"),
							"wrap");
					messagePanel.add(new JLabel("(It may destroy existing extents)"), "wrap");
					final JRadioButton considerAllBtn = new JRadioButton("Consider all geosets for calculation");
					final JRadioButton considerCurrentBtn = new JRadioButton(
							"Consider current editable geosets for calculation");
					final ButtonGroup buttonGroup = new ButtonGroup();
					buttonGroup.add(considerAllBtn);
					buttonGroup.add(considerCurrentBtn);
					considerAllBtn.setSelected(true);
					messagePanel.add(considerAllBtn, "wrap");
					messagePanel.add(considerCurrentBtn, "wrap");
					final int userChoice = JOptionPane.showConfirmDialog(MainPanel.this, messagePanel, "Message",
							JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
					if (userChoice == JOptionPane.YES_OPTION) {
						mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor()
								.recalcExtents(considerCurrentBtn.isSelected()));
					}
				}
			}
			catch (final Exception exc) {
				exc.printStackTrace();
				ExceptionPopup.display(exc);
			}
			repaint();
		}
	};
	AbstractAction flipAllUVsUAction = new AbstractAction("Flip All UVs U") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			for (final Geoset geo : currentMDL().getGeosets()) {
				for (final UVLayer layer : geo.getUVLayers()) {
					for (int i = 0; i < layer.numTVerteces(); i++) {
						final TVertex tvert = layer.getTVertex(i);
						tvert.y = 1.0 - tvert.y;
					}
				}
			}
			repaint();
		}
	};
	AbstractAction flipAllUVsVAction = new AbstractAction("Flip All UVs V") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			// TODO this should be an action
			for (final Geoset geo : currentMDL().getGeosets()) {
				for (final UVLayer layer : geo.getUVLayers()) {
					for (int i = 0; i < layer.numTVerteces(); i++) {
						final TVertex tvert = layer.getTVertex(i);
						tvert.y = 1.0 - tvert.y;
					}
				}
			}
			repaint();
		}
	};
	AbstractAction inverseAllUVsAction = new AbstractAction("Swap UVs U for V") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			// TODO this should be an action
			for (final Geoset geo : currentMDL().getGeosets()) {
				for (final UVLayer layer : geo.getUVLayers()) {
					for (int i = 0; i < layer.numTVerteces(); i++) {
						final TVertex tvert = layer.getTVertex(i);
						final double temp = tvert.x;
						tvert.x = tvert.y;
						tvert.y = temp;
					}
				}
			}
			repaint();
		}
	};
	AbstractAction mirrorXAction = new AbstractAction("Mirror X") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				final Vertex selectionCenter = mpanel.getModelEditorManager().getModelEditor().getSelectionCenter();
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().mirror((byte) 0,
						mirrorFlip.isSelected(), selectionCenter.x, selectionCenter.y, selectionCenter.z));
			}
			repaint();
		}
	};
	AbstractAction mirrorYAction = new AbstractAction("Mirror Y") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				final Vertex selectionCenter = mpanel.getModelEditorManager().getModelEditor().getSelectionCenter();

				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().mirror((byte) 1,
						mirrorFlip.isSelected(), selectionCenter.x, selectionCenter.y, selectionCenter.z));
			}
			repaint();
		}
	};
	AbstractAction mirrorZAction = new AbstractAction("Mirror Z") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				final Vertex selectionCenter = mpanel.getModelEditorManager().getModelEditor().getSelectionCenter();

				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().mirror((byte) 2,
						mirrorFlip.isSelected(), selectionCenter.x, selectionCenter.y, selectionCenter.z));
			}
			repaint();
		}
	};
	AbstractAction insideOutAction = new AbstractAction("Inside Out") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager().pushAction(mpanel.getModelEditorManager().getModelEditor().flipSelectedFaces());
			}
			repaint();
		}
	};
	AbstractAction insideOutNormalsAction = new AbstractAction("Inside Out Normals") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.getUndoManager()
						.pushAction(mpanel.getModelEditorManager().getModelEditor().flipSelectedNormals());
			}
			repaint();
		}
	};
	AbstractAction viewMatricesAction = new AbstractAction("View Matrices") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ModelPanel mpanel = currentModelPanel();
			if (mpanel != null) {
				mpanel.viewMatrices();
			}
			repaint();
		}
	};
	AbstractAction openAnimationViewerAction = new OpenViewAction("Animation Preview", new OpenViewGetter() {
		@Override
		public View getView() {
			return previewView;
		}
	});
	AbstractAction openAnimationControllerAction = new OpenViewAction("Animation Controller", new OpenViewGetter() {
		@Override
		public View getView() {
			return animationControllerView;
		}
	});
	AbstractAction openCameraControllerAction = new OpenViewAction("Camera Controller", new OpenViewGetter() {
		@Override
		public View getView() {
			return cameraControllerView;
		}
	});
	AbstractAction openModelingTabAction = new OpenViewAction("Modeling", new OpenViewGetter() {
		@Override
		public View getView() {
			return creatorView;
		}
	});
	AbstractAction openPerspectiveAction = new OpenViewAction("Perspective", new OpenViewGetter() {
		@Override
		public View getView() {
			return perspectiveView;
		}
	});
	AbstractAction openOutlinerAction = new OpenViewAction("Outliner", new OpenViewGetter() {
		@Override
		public View getView() {
			return viewportControllerWindowView;
		}
	});
	AbstractAction openSideAction = new OpenViewAction("Side", new OpenViewGetter() {
		@Override
		public View getView() {
			return leftView;
		}
	});
	AbstractAction openTimeSliderAction = new OpenViewAction("Footer", new OpenViewGetter() {
		@Override
		public View getView() {
			return timeSliderView;
		}
	});
	AbstractAction openFrontAction = new OpenViewAction("Front", new OpenViewGetter() {
		@Override
		public View getView() {
			return frontView;
		}
	});
	AbstractAction openBottomAction = new OpenViewAction("Bottom", new OpenViewGetter() {
		@Override
		public View getView() {
			return bottomView;
		}
	});
	AbstractAction openToolsAction = new OpenViewAction("Tools", new OpenViewGetter() {
		@Override
		public View getView() {
			return toolView;
		}
	});
	AbstractAction openModelDataContentsViewAction = new OpenViewAction("Contents", new OpenViewGetter() {
		@Override
		public View getView() {
			return modelDataView;
		}
	});
	AbstractAction openModelDataComponentsViewAction = new OpenViewAction("Component", new OpenViewGetter() {
		@Override
		public View getView() {
			return modelComponentView;
		}
	});
	AbstractAction openTracksViewAction = new OpenViewAction("Tracks", new OpenViewGetter() {
		@Override
		public View getView() {
			return tracksView;
		}
	});
	AbstractAction openTextViewAction = new OpenViewAction("Text", new OpenViewGetter() {
		@Override
		public View getView() {
			return mdlTextView;
		}
	});
	AbstractAction hackerViewAction = new OpenViewAction("Matrix Eater Script", new OpenViewGetter() {
		@Override
		public View getView() {
			return hackerView;
		}
	});
	AbstractAction openPreferencesAction = new AbstractAction("Open Preferences") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final ProgramPreferences programPreferences = new ProgramPreferences();
			programPreferences.loadFrom(prefs);
			final List<DataSourceDescriptor> priorDataSources = SaveProfile.get().getDataSources();
			final ProgramPreferencesPanel programPreferencesPanel = new ProgramPreferencesPanel(programPreferences,
					priorDataSources);
			// final JFrame frame = new JFrame("Preferences");
			// frame.setIconImage(MainFrame.frame.getIconImage());
			// frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
			// frame.setContentPane(programPreferencesPanel);
			// frame.pack();
			// frame.setLocationRelativeTo(MainPanel.this);
			// frame.setVisible(true);

			final int ret = JOptionPane.showConfirmDialog(MainPanel.this, programPreferencesPanel, "Preferences",
					JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
			if (ret == JOptionPane.OK_OPTION) {
				prefs.loadFrom(programPreferences);
				final List<DataSourceDescriptor> dataSources = programPreferencesPanel.getDataSources();
				final boolean changedDataSources = (dataSources != null) && !dataSources.equals(priorDataSources);
				if (changedDataSources) {
					SaveProfile.get().setDataSources(dataSources);
				}
				SaveProfile.save();
				if (changedDataSources) {
					dataSourcesChanged();
				}
				updateUIFromProgramPreferences();
			}
		}
	};
	AbstractAction openMPQViewerAction = new AbstractAction("Open MPQ Browser") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final View view = createMPQBrowser();
			rootWindow.setWindow(new SplitWindow(true, 0.75f, rootWindow.getWindow(), view));
		}
	};
	AbstractAction openUnitViewerAction = new AbstractAction("Open Unit Browser") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final UnitEditorTree unitEditorTree = createUnitEditorTree();
			rootWindow.setWindow(new SplitWindow(true, 0.75f, rootWindow.getWindow(),
					new View("Unit Browser",
							new ImageIcon(MainFrame.frame.getIconImage().getScaledInstance(16, 16, Image.SCALE_FAST)),
							new JScrollPane(unitEditorTree))));
		}
	};
	AbstractAction openDoodadViewerAction = new AbstractAction("Open Doodad Browser") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final UnitEditorTree unitEditorTree = new UnitEditorTree(getDoodadData(), new DoodadTabTreeBrowserBuilder(),
					getUnitEditorSettings(), WorldEditorDataType.DOODADS);
			unitEditorTree.selectFirstUnit();
			// final FloatingWindow floatingWindow =
			// rootWindow.createFloatingWindow(rootWindow.getLocation(),
			// mpqBrowser.getPreferredSize(),
			// new View("MPQ Browser",
			// new ImageIcon(MainFrame.frame.getIconImage().getScaledInstance(16, 16,
			// Image.SCALE_FAST)),
			// mpqBrowser));
			// floatingWindow.getTopLevelAncestor().setVisible(true);
			unitEditorTree.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(final MouseEvent e) {
					try {
						if (e.getClickCount() >= 2) {
							final TreePath currentUnitTreePath = unitEditorTree.getSelectionPath();
							if (currentUnitTreePath != null) {
								final DefaultMutableTreeNode o = (DefaultMutableTreeNode) currentUnitTreePath
										.getLastPathComponent();
								if (o.getUserObject() instanceof MutableGameObject) {
									final MutableGameObject obj = (MutableGameObject) o.getUserObject();

									SaveProfile.get().addRecentFetch(new RecentFetch(RecentFetchType.DOODAD_BROWSER,
											obj.getAlias().asStringValue(), obj.getName(), null));
									updateRecent();

									loadStreamMdxForEachDoodadVariation(obj);
								}
							}
						}
					}
					catch (final Exception exc) {
						exc.printStackTrace();
						ExceptionPopup.display(exc);
					}
				}
			});
			rootWindow.setWindow(new SplitWindow(true, 0.75f, rootWindow.getWindow(),
					new View("Doodad Browser",
							new ImageIcon(MainFrame.frame.getIconImage().getScaledInstance(16, 16, Image.SCALE_FAST)),
							new JScrollPane(unitEditorTree))));
		}
	};
	AbstractAction openHiveViewerAction = new AbstractAction("Open Hive Browser") {
		@Override
		public void actionPerformed(final ActionEvent e) {
			final JPanel panel = new JPanel();
			panel.setLayout(new BorderLayout());
			panel.add(BorderLayout.BEFORE_FIRST_LINE, new JLabel(POWERED_BY_HIVE));
			// final JPanel resourceFilters = new JPanel();
			// resourceFilters.setBorder(BorderFactory.createTitledBorder("Resource
			// Filters"));
			// panel.add(BorderLayout.BEFORE_LINE_BEGINS, resourceFilters);
			// resourceFilters.add(new JLabel("Resource Type"));
			// resourceFilters.add(new JComboBox<>(new String[] { "Any" }));
			final JList<String> view = new JList<>(
					new String[] { "Bongo Bongo (Phantom Shadow Beast)", "Other Model", "Other Model" });
			view.setCellRenderer(new DefaultListCellRenderer() {
				@Override
				public Component getListCellRendererComponent(final javax.swing.JList<?> list, final Object value,
						final int index, final boolean isSelected, final boolean cellHasFocus) {
					final Component listCellRendererComponent = super.getListCellRendererComponent(list, value, index,
							isSelected, cellHasFocus);
					final ImageIcon icon = new ImageIcon(MainPanel.class.getResource("ImageBin/deleteme.png"));
					setIcon(new ImageIcon(icon.getImage().getScaledInstance(48, 32, Image.SCALE_DEFAULT)));
					return listCellRendererComponent;
				}
			});
			panel.add(BorderLayout.BEFORE_LINE_BEGINS, new JScrollPane(view));

			final JPanel tags = new JPanel();
			tags.setBorder(BorderFactory.createTitledBorder("Tags"));
			tags.setLayout(new GridLayout(30, 1));
			tags.add(new JCheckBox("Results must include all selected tags"));
			tags.add(new JSeparator());
			tags.add(new JLabel("Types (Models)"));
			tags.add(new JSeparator());
			tags.add(new JCheckBox("Building"));
			tags.add(new JCheckBox("Doodad"));
			tags.add(new JCheckBox("Item"));
			tags.add(new JCheckBox("User Interface"));
			panel.add(BorderLayout.CENTER, tags);
			// final FloatingWindow floatingWindow =
			// rootWindow.createFloatingWindow(rootWindow.getLocation(),
			// mpqBrowser.getPreferredSize(),
			// new View("MPQ Browser",
			// new ImageIcon(MainFrame.frame.getIconImage().getScaledInstance(16, 16,
			// Image.SCALE_FAST)),
			// mpqBrowser));
			// floatingWindow.getTopLevelAncestor().setVisible(true);
			rootWindow.setWindow(new SplitWindow(true, 0.75f, rootWindow.getWindow(), new View("Hive Browser",
					new ImageIcon(MainFrame.frame.getIconImage().getScaledInstance(16, 16, Image.SCALE_FAST)), panel)));
		}
	};
	private final Runnable animationModeDeleteListener = new Runnable() {
		@Override
		public void run() {
			timeSliderPanel.deleteSelectedKeyframes();
		}
	};
	private ToolbarButtonGroup<SelectionItemTypes> selectionItemTypeGroup;
	private ToolbarButtonGroup<SelectionMode> selectionModeGroup;
	private ToolbarButtonGroup<ToolbarActionButtonType> actionTypeGroup;
	private final ModelStructureChangeListener modelStructureChangeListener;
	private JMenuItem combineAnims;
	private JMenuItem exportAnimatedToStaticMesh;
	private JMenuItem exportAnimatedFramePNG;
	private final ViewportTransferHandler viewportTransferHandler;
	private StringViewMap viewMap;
	private RootWindow rootWindow;
	private View viewportControllerWindowView, toolView, modelDataView, tracksView, modelComponentView;
	private ControllableTimeBoundProvider timeBoundProvider;
	private ActivityDescriptor currentActivity;

	public MainPanel() {
		super();

		add(createJToolBar());
		// testArea = new PerspDisplayPanel("Graphic Test",2,0);
		// //botArea.setViewport(0,1);
		// add(testArea);

		final JLabel[] divider = new JLabel[3];
		for (int i = 0; i < divider.length; i++) {
			divider[i] = new JLabel("----------");
		}
		for (int i = 0; i < mouseCoordDisplay.length; i++) {
			mouseCoordDisplay[i] = new JTextField("");
			mouseCoordDisplay[i].setMaximumSize(new Dimension(80, 18));
			mouseCoordDisplay[i].setMinimumSize(new Dimension(50, 15));
			mouseCoordDisplay[i].setEditable(false);
		}
		modelStructureChangeListener = new ModelStructureChangeListenerImplementation(new ModelReference() {
			@Override
			public EditableModel getModel() {
				return currentModelPanel().getModel();
			}
		});
		animatedRenderEnvironment = new TimeEnvironmentImpl();
		blpPanel = new BLPPanel(null);
		timeSliderPanel = new TimeSliderPanel(animatedRenderEnvironment, modelStructureChangeListener, prefs);
		timeSliderPanel.setDrawing(false);
		timeSliderPanel.addListener(new TimeSliderTimeListener() {
			@Override
			public void timeChanged(final int currentTime) {
				animatedRenderEnvironment.setCurrentTime(currentTime - animatedRenderEnvironment.getStart());
				if (currentModelPanel() != null) {
					currentModelPanel().getEditorRenderModel().updateNodes(true, false);
					currentModelPanel().repaintSelfAndRelatedChildren();
				}
			}
		});
//		timeSliderPanel.addListener(creatorPanel);
		animatedRenderEnvironment.addChangeListener(new TimeBoundChangeListener() {
			@Override
			public void timeBoundsChanged(final int start, final int end) {
				final Integer globalSeq = animatedRenderEnvironment.getGlobalSeq();
				if (globalSeq != null) {
					creatorPanel.setChosenGlobalSeq(globalSeq);
				}
				else {
					final ModelPanel modelPanel = currentModelPanel();
					if (modelPanel != null) {
						boolean foundAnim = false;
						for (final Animation animation : modelPanel.getModel().getAnims()) {
							if ((animation.getStart() == start) && (animation.getEnd() == end)) {
								creatorPanel.setChosenAnimation(animation);
								foundAnim = true;
								break;
							}
						}
						if (!foundAnim) {
							creatorPanel.setChosenAnimation(null);
						}
					}

				}
			}
		});
		setKeyframe = new JButton(RMSIcons.setKeyframeIcon);
		setKeyframe.setMargin(new Insets(0, 0, 0, 0));
		setKeyframe.setToolTipText("Create Keyframe");
		setKeyframe.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final ModelPanel mpanel = currentModelPanel();
				if (mpanel != null) {
					mpanel.getUndoManager()
							.pushAction(mpanel.getModelEditorManager().getModelEditor().createKeyframe(actionType));
				}
				repaintSelfAndChildren(mpanel);
			}
		});
		setTimeBounds = new JButton(RMSIcons.setTimeBoundsIcon);
		setTimeBounds.setMargin(new Insets(0, 0, 0, 0));
		setTimeBounds.setToolTipText("Choose Time Bounds");
		setTimeBounds.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final ModelPanel modelPanel = currentModelPanel();
				if (modelPanel == null) {
					JOptionPane.showMessageDialog(MainPanel.this, "Please open a model file.", "Error",
							JOptionPane.ERROR_MESSAGE);
					return;
				}
				final TimeBoundChooserPanel timeBoundChooserPanel = new TimeBoundChooserPanel(
						modelPanel.getModelViewManager(), modelStructureChangeListener, new Callback<Animation>() {

							@Override
							public void run(final Animation object) {
								GUIUtils.bringToFront(modelComponentView);
								modelPanel.getModelComponentBrowserTree().selectObject(object);
							}
						});
				final int confirmDialogResult = JOptionPane.showConfirmDialog(MainPanel.this, timeBoundChooserPanel,
						"Set Time Bounds", JOptionPane.OK_CANCEL_OPTION);
				if (confirmDialogResult == JOptionPane.OK_OPTION) {
					timeBoundChooserPanel.applyTo(animatedRenderEnvironment);
					if (modelPanel != null) {
						modelPanel.getEditorRenderModel().refreshFromEditor(animatedRenderEnvironment,
								modelPanel.getPerspArea().getViewport().getViewerCamera(),
								modelPanel.getPerspArea().getViewport());
						modelPanel.getEditorRenderModel().updateNodes(true, false);
					}
				}
			}
		});

		animationModeButton = new ModeButton("Animate");
		animationModeButton.setVisible(false);// TODO remove this if unused

		contextMenu = new JPopupMenu();
		contextClose = new JMenuItem("Close");
		contextClose.addActionListener(this);
		contextMenu.add(contextClose);

		contextCloseOthers = new JMenuItem("Close Others");
		contextCloseOthers.addActionListener(this);
		contextMenu.add(contextCloseOthers);

		contextCloseAll = new JMenuItem("Close All");
		contextCloseAll.addActionListener(this);
		contextMenu.add(contextCloseAll);

		modelPanels = new ArrayList<>();
		final JPanel toolsPanel = new JPanel();
		toolsPanel.setMaximumSize(new Dimension(30, 999999));
		final GroupLayout layout = new GroupLayout(this);
		toolbar.setMaximumSize(new Dimension(80000, 48));
		viewMap = new StringViewMap();
		rootWindow = new RootWindow(viewMap);
		rootWindow.addListener(new DockingWindowListener() {
			@Override
			public void windowUndocking(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowUndocked(final DockingWindow dockingWindow) {
				SwingUtilities.invokeLater(new Runnable() {
					@Override
					public void run() {
						SwingUtilities.invokeLater(new Runnable() {
							@Override
							public void run() {
								if (dockingWindow instanceof View) {
									final Component component = ((View) dockingWindow).getComponent();
									if (component instanceof JComponent) {
										linkActions(((JComponent) component).getRootPane());
//										linkActions(((JComponent) component));
									}
								}
//								final Container topLevelAncestor = dockingWindow.getTopLevelAncestor();
//								if (topLevelAncestor instanceof JComponent) {
//									linkActions(((JComponent) topLevelAncestor).getRootPane());
//									linkActions(((JComponent) topLevelAncestor));
//								}
//								topLevelAncestor.setVisible(false);
							}
						});
					}
				});
			}

			@Override
			public void windowShown(final DockingWindow arg0) {
			}

			@Override
			public void windowRestoring(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowRestored(final DockingWindow arg0) {
			}

			@Override
			public void windowRemoved(final DockingWindow arg0, final DockingWindow arg1) {
			}

			@Override
			public void windowMinimizing(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowMinimized(final DockingWindow arg0) {
			}

			@Override
			public void windowMaximizing(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowMaximized(final DockingWindow arg0) {
			}

			@Override
			public void windowHidden(final DockingWindow arg0) {
			}

			@Override
			public void windowDocking(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowDocked(final DockingWindow arg0) {
			}

			@Override
			public void windowClosing(final DockingWindow arg0) throws OperationAbortedException {
			}

			@Override
			public void windowClosed(final DockingWindow arg0) {
			}

			@Override
			public void windowAdded(final DockingWindow arg0, final DockingWindow arg1) {
			}

			@Override
			public void viewFocusChanged(final View arg0, final View arg1) {
			}
		});
		final JPanel jPanel = new JPanel();
		jPanel.add(new JLabel("..."));
		viewportControllerWindowView = new View("Outliner", null, jPanel);// GlobalIcons.geoIcon
//		viewportControllerWindowView.getWindowProperties().setCloseEnabled(false);
//		viewportControllerWindowView.getWindowProperties().setMaximizeEnabled(true);
//		viewportControllerWindowView.getWindowProperties().setMinimizeEnabled(true);
//		viewportControllerWindowView.getWindowProperties().setRestoreEnabled(true);
		toolView = new View("Tools", null, new JPanel());
		final JPanel contentsDummy = new JPanel();
		contentsDummy.add(new JLabel("..."));
		modelDataView = new View("Contents", null, contentsDummy);
		tracksView = new View("Tracks", null, new JPanel());
		modelComponentView = new View("Component", null, new JPanel());
//		toolView.getWindowProperties().setCloseEnabled(false);
		rootWindow.getWindowProperties().getTabProperties().getTitledTabProperties()
				.setSizePolicy(TitledTabSizePolicy.EQUAL_SIZE);
		rootWindow.getRootWindowProperties().getViewProperties().getViewTitleBarProperties().setVisible(true);
		rootWindow.getWindowProperties().getTabProperties().getTitledTabProperties()
				.setBorderSizePolicy(TitledTabBorderSizePolicy.EQUAL_SIZE);
		rootWindow.getRootWindowProperties().getTabWindowProperties().getTabbedPanelProperties().getTabAreaProperties()
				.setTabAreaVisiblePolicy(TabAreaVisiblePolicy.MORE_THAN_ONE_TAB);
		rootWindow.setBackground(Color.GREEN);
		rootWindow.setForeground(Color.GREEN);
		final Runnable fixit = new Runnable() {
			@Override
			public void run() {
				traverseAndReset(rootWindow);
				traverseAndFix(rootWindow);
			}
		};
		rootWindow.addListener(new DockingWindowListener() {

			@Override
			public void windowUndocking(final DockingWindow removedWindow) throws OperationAbortedException {
				if (OLDMODE) {
					if (removedWindow instanceof View) {
						final View view = (View) removedWindow;
						view.getViewProperties().getViewTitleBarProperties().setVisible(true);
						System.out.println(
								view.getTitle() + ": (windowUndocking removedWindow as view) title bar visible now");
					}
				}
				else {
					SwingUtilities.invokeLater(fixit);
				}
			}

			@Override
			public void windowUndocked(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowShown(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowRestoring(final DockingWindow arg0) throws OperationAbortedException {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowRestored(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowRemoved(final DockingWindow removedFromWindow, final DockingWindow removedWindow) {
				if (OLDMODE) {
					if (removedFromWindow instanceof TabWindow) {
						if (removedWindow instanceof View) {
							final View view = (View) removedWindow;
							view.getViewProperties().getViewTitleBarProperties().setVisible(true);
							System.out.println(view.getTitle() + ": (removedWindow as view) title bar visible now");
						}
						final TabWindow tabWindow = (TabWindow) removedFromWindow;
						if (tabWindow.getChildWindowCount() == 1) {
							final DockingWindow childWindow = tabWindow.getChildWindow(0);
							if (childWindow instanceof View) {
								final View singleChildView = (View) childWindow;
								System.out.println(singleChildView.getTitle()
										+ ": (singleChildView, windowRemoved()) title bar visible now");
								singleChildView.getViewProperties().getViewTitleBarProperties().setVisible(true);
							}
						}
						else if (tabWindow.getChildWindowCount() == 0) {
							System.out.println(
									tabWindow.getTitle() + ": force close because 0 child windows in windowRemoved()");
//						tabWindow.close();
						}
					}
				}
				else {
					SwingUtilities.invokeLater(fixit);
				}
			}

			@Override
			public void windowMinimizing(final DockingWindow arg0) throws OperationAbortedException {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowMinimized(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowMaximizing(final DockingWindow arg0) throws OperationAbortedException {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowMaximized(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowHidden(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowDocking(final DockingWindow arg0) throws OperationAbortedException {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowDocked(final DockingWindow arg0) {
				// TODO Auto-generated method stub

			}

			@Override
			public void windowClosing(final DockingWindow closingWindow) throws OperationAbortedException {
				if (OLDMODE) {
					if (closingWindow.getWindowParent() instanceof TabWindow) {
						if (closingWindow instanceof View) {
							final View view = (View) closingWindow;
							view.getViewProperties().getViewTitleBarProperties().setVisible(true);
							System.out.println(view.getTitle() + ": (closingWindow as view) title bar visible now");
						}
						final TabWindow tabWindow = (TabWindow) closingWindow.getWindowParent();
						if (tabWindow.getChildWindowCount() == 1) {
							final DockingWindow childWindow = tabWindow.getChildWindow(0);
							if (childWindow instanceof View) {
								final View singleChildView = (View) childWindow;
								singleChildView.getViewProperties().getViewTitleBarProperties().setVisible(true);
								System.out.println(singleChildView.getTitle()
										+ ": (singleChildView, windowClosing()) title bar visible now");
							}
						}
						else if (tabWindow.getChildWindowCount() == 0) {
							System.out.println(
									tabWindow.getTitle() + ": force close because 0 child windows in windowClosing()");
							tabWindow.close();
						}
					}
				}
				else {
					SwingUtilities.invokeLater(fixit);
				}
			}

			@Override
			public void windowClosed(final DockingWindow closedWindow) {
			}

			@Override
			public void windowAdded(final DockingWindow addedToWindow, final DockingWindow addedWindow) {
				if (OLDMODE) {
					if (addedToWindow instanceof TabWindow) {
						final TabWindow tabWindow = (TabWindow) addedToWindow;
						if (tabWindow.getChildWindowCount() == 2) {
							for (int i = 0; i < 2; i++) {
								final DockingWindow childWindow = tabWindow.getChildWindow(i);
								if (childWindow instanceof View) {
									final View singleChildView = (View) childWindow;
									singleChildView.getViewProperties().getViewTitleBarProperties().setVisible(false);
									System.out.println(singleChildView.getTitle()
											+ ": (singleChildView as view, windowAdded()) title bar NOT visible now");
								}
							}
						}
						if (addedWindow instanceof View) {
							final View view = (View) addedWindow;
							view.getViewProperties().getViewTitleBarProperties().setVisible(false);
							System.out.println(view.getTitle() + ": (addedWindow as view) title bar NOT visible now");
						}
					}
				}
				else {
					SwingUtilities.invokeLater(fixit);
				}
			}

			@Override
			public void viewFocusChanged(final View arg0, final View arg1) {
				// TODO Auto-generated method stub

			}
		});
		leftView = new View("Side", null, new JPanel());
		frontView = new View("Front", null, new JPanel());
		bottomView = new View("Bottom", null, new JPanel());
		perspectiveView = new View("Perspective", null, new JPanel());

		final DefaultStyledDocument panel = new DefaultStyledDocument();
		final JTextPane epane = new JTextPane();
		epane.setEditable(false);
		epane.setForeground(Color.BLACK);
		epane.setBackground(Color.WHITE);
		final RTFEditorKit rtfk = new RTFEditorKit();
		try {
			rtfk.read(MpqCodebase.get().getResourceAsStream("docs/welcome.rtf"), panel, 0);
		}
		catch (final MalformedURLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		catch (final IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		catch (final BadLocationException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		epane.setDocument(panel);

		previewView = new View("Preview", null, new JScrollPane(epane));
		final JPanel timeSliderAndExtra = new JPanel();
		final GroupLayout tsaeLayout = new GroupLayout(timeSliderAndExtra);
		final Component horizontalGlue = Box.createHorizontalGlue();
		final Component verticalGlue = Box.createVerticalGlue();
		tsaeLayout.setHorizontalGroup(
				tsaeLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(timeSliderPanel)
						.addGroup(tsaeLayout.createSequentialGroup().addComponent(mouseCoordDisplay[0])
								.addComponent(mouseCoordDisplay[1]).addComponent(mouseCoordDisplay[2])
								.addComponent(horizontalGlue).addComponent(setKeyframe).addComponent(setTimeBounds)));
		tsaeLayout.setVerticalGroup(tsaeLayout.createSequentialGroup().addComponent(timeSliderPanel).addGroup(
				tsaeLayout.createParallelGroup(GroupLayout.Alignment.CENTER).addComponent(mouseCoordDisplay[0])
						.addComponent(mouseCoordDisplay[1]).addComponent(mouseCoordDisplay[2])
						.addComponent(horizontalGlue).addComponent(setKeyframe).addComponent(setTimeBounds)));
		timeSliderAndExtra.setLayout(tsaeLayout);

		timeSliderView = new View("Footer", null, timeSliderAndExtra);
		final JPanel hackerPanel = new JPanel(new BorderLayout());
		final RSyntaxTextArea matrixEaterScriptTextArea = new RSyntaxTextArea(20, 60);
		matrixEaterScriptTextArea.setCodeFoldingEnabled(true);
		matrixEaterScriptTextArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVASCRIPT);
		hackerPanel.add(new RTextScrollPane(matrixEaterScriptTextArea), BorderLayout.CENTER);
		final JButton run = new JButton("Run",
				new ImageIcon(BLPHandler.get().getGameTex("ReplaceableTextures\\CommandButtons\\BTNReplay-Play.blp")
						.getScaledInstance(24, 24, Image.SCALE_FAST)));
		run.addActionListener(new ActionListener() {
			ScriptEngineManager factory = new ScriptEngineManager();

			@Override
			public void actionPerformed(final ActionEvent e) {
				final String text = matrixEaterScriptTextArea.getText();
				final ScriptEngine engine = factory.getEngineByName("JavaScript");
				final ModelPanel modelPanel = currentModelPanel();
				if (modelPanel != null) {
					engine.put("modelPanel", modelPanel);
					engine.put("model", modelPanel.getModel());
					engine.put("world", MainPanel.this);
					try {
						engine.eval(text);
					}
					catch (final ScriptException e1) {
						e1.printStackTrace();
						JOptionPane.showMessageDialog(MainPanel.this, e1.getMessage(), "Error",
								JOptionPane.ERROR_MESSAGE);
					}
				}
				else {
					JOptionPane.showMessageDialog(MainPanel.this, "Must open a file!", "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		hackerPanel.add(run, BorderLayout.NORTH);
		hackerView = new View("Matrix Eater Script", null, hackerPanel);

		final JPanel mdlEditorPanel = new JPanel(new BorderLayout());

		mdlEditorTextArea = new RSyntaxTextArea(20, 60);
		mdlEditorTextArea.setCodeFoldingEnabled(true);
		mdlEditorTextArea.setSyntaxEditingStyle(SyntaxConstants.SYNTAX_STYLE_JAVASCRIPT);
		mdlEditorPanel.add(new RTextScrollPane(mdlEditorTextArea), BorderLayout.CENTER);
		final JButton refresh = new JButton("Refresh");
		final JButton apply = new JButton("Apply");
		final JButton mdlTextFind = new JButton("Find (F3)");
		mdlTextFind.setEnabled(false);
		refresh.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final ModelPanel currentModelPanel2 = currentModelPanel();
				if (currentModelPanel2 != null) {
					loadMDLText(currentModelPanel2);
				}
			}
		});
		apply.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				final ModelPanel currentModelPanel2 = currentModelPanel();
				if (currentModelPanel2 != null) {
					final String text = mdlEditorTextArea.getText();
					final EditableModel newParsedModel = EditableModel
							.read(new ByteArrayInputStream(text.getBytes(Charset.forName("utf-8"))));
					final SetModelContentsAction action = new SetModelContentsAction(newParsedModel, currentMDL(),
							new Callback<EditableModel>() {
								@Override
								public void run(final EditableModel model) {
									final File previousFileRef = currentModelPanel2.getModel().getFileRef();
									currentModelPanel2.setModel(model);
									model.setFileRef(previousFileRef); // always maintain this file ref... as a TODO,
																		// note that it should probably not be stored on
																		// the EditableModel class (contrary to how it
																		// is currently)
									reloadGUI();
								}
							});
					action.redo();

					currentModelPanel2.getUndoManager().pushAction(action);
				}
			}
		});
		final JPanel mdlEditorButtonsPanel = new JPanel();
		…38968 tokens truncated… null) {
			loadStreamMdx(MpqCodebase.get().getResourceAsStream(filepath), true, true,
					new ImageIcon(unitFetched.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT)));
			final String portrait = filepath.substring(0, filepath.lastIndexOf('.')) + "_portrait"
					+ filepath.substring(filepath.lastIndexOf('.'), filepath.length());
			if (prefs.isLoadPortraits() && MpqCodebase.get().has(portrait)) {
				loadStreamMdx(MpqCodebase.get().getResourceAsStream(portrait), true, false,
						new ImageIcon(unitFetched.getImage().getScaledInstance(16, 16, Image.SCALE_DEFAULT)));
			}
			toolsMenu.getAccessibleContext().setAccessibleDescription(
					"Allows the user to control which parts of the model are displayed for editing.");
			toolsMenu.setEnabled(true);
		}
	}

	private void loadStreamMdxForEachDoodadVariation(final MutableGameObject obj) {
		final int numberOfVariations = obj.getFieldAsInteger(War3ID.fromString("dvar"), 0);
		if (numberOfVariations > 1) {
			for (int i = 0; i < numberOfVariations; i++) {
				final String path = convertPathToMDX(obj.getFieldAsString(War3ID.fromString("dfil"), 0) + i + ".mdl");
				final String portrait = ModelUtils.getPortrait(path);
				final ImageIcon icon = new ImageIcon(com.hiveworkshop.wc3.util.IconUtils
						.getIcon(obj, WorldEditorDataType.DOODADS).getScaledInstance(16, 16, Image.SCALE_DEFAULT));

				System.out.println(path);
				loadStreamMdx(MpqCodebase.get().getResourceAsStream(path), true, i == 0, icon);
				if (prefs.isLoadPortraits() && MpqCodebase.get().has(portrait)) {
					loadStreamMdx(MpqCodebase.get().getResourceAsStream(portrait), true, false, icon);
				}
			}
		}
		else {
			final String path = convertPathToMDX(obj.getFieldAsString(War3ID.fromString("dfil"), 0));
			final String portrait = ModelUtils.getPortrait(path);
			final ImageIcon icon = new ImageIcon(com.hiveworkshop.wc3.util.IconUtils
					.getIcon(obj, WorldEditorDataType.DOODADS).getScaledInstance(16, 16, Image.SCALE_DEFAULT));
			System.out.println(path);
			loadStreamMdx(MpqCodebase.get().getResourceAsStream(path), true, true, icon);
			if (prefs.isLoadPortraits() && MpqCodebase.get().has(portrait)) {
				loadStreamMdx(MpqCodebase.get().getResourceAsStream(portrait), true, false, icon);
			}
		}
		toolsMenu.getAccessibleContext().setAccessibleDescription(
				"Allows the user to control which parts of the model are displayed for editing.");
		toolsMenu.setEnabled(true);
	}

	private void dataSourcesChanged() {
		for (final ModelPanel modelPanel : modelPanels) {
			final PerspDisplayPanel pdp = modelPanel.getPerspArea();
			pdp.reloadAllTextures();
			modelPanel.getAnimationViewer().reloadAllTextures();
		}
		directoryChangeNotifier.dataSourcesChanged();
	}

	private void simplifyKeyframes() {
		final EditableModel currentMDL = currentMDL();
		currentMDL.simplifyKeyframes();
	}

	private boolean onClickSaveAs() {
		final EditableModel current = currentMDL();
		return onClickSaveAs(current, defaultFileSaveAsCallback);
	}

	private final Consumer<File> defaultFileSaveAsCallback = new Consumer<File>() {
		@Override
		public void accept(final File t) {
			final FileFilter ff = fc.getFileFilter();
			final String ext = ff.accept(new File("junk.mdl")) ? ".mdl" : ".mdx";
			currentMDL().printTo(t, prefs.isAlwaysUseMinimalMatricesInHD());
			if (ext.equals(".mdl")) {
				currentMDL().printTo(t, prefs.isAlwaysUseMinimalMatricesInHD());
			}
			else {
				final MdxModel model = new MdxModel(currentMDL(), prefs.isAlwaysUseMinimalMatricesInHD());
				try (BlizzardDataOutputStream writer = new BlizzardDataOutputStream(t)) {
					model.save(writer);
				}
				catch (final FileNotFoundException e1) {
					e1.printStackTrace();
				}
				catch (final IOException e1) {
					e1.printStackTrace();
				}
			}
			currentMDL().setFileRef(t);
			// currentMDLDisp().resetBeenSaved();
			// TODO reset been saved
			currentModelPanel().getMenuItem().setName(t.getName().split("\\.")[0]);
			currentModelPanel().getMenuItem().setToolTipText(t.getPath());
		}
	};

	private boolean onClickSaveAs(final EditableModel current, final Consumer<File> fileCallback) {
		try {
			fc.setDialogTitle("Save as");
			if ((current != null) && !current.isTemp() && (current.getFile() != null)) {
				fc.setCurrentDirectory(current.getFile().getParentFile());
				fc.setSelectedFile(current.getFile());
			}
			else if (profile.getPath() != null) {
				fc.setCurrentDirectory(new File(profile.getPath()));
			}
			final int returnValue = fc.showSaveDialog(this);
			File temp = fc.getSelectedFile();
			if (returnValue == JFileChooser.APPROVE_OPTION) {
				if (temp != null) {
					final FileFilter ff = fc.getFileFilter();
					final String ext = ff.accept(new File("junk.mdl")) ? ".mdl" : ".mdx";
					if (ff.accept(new File("junk.obj"))) {
						throw new UnsupportedOperationException("OBJ saving has not been coded yet.");
					}
					final String name = temp.getName();
					if (name.lastIndexOf('.') != -1) {
						if (!name.substring(name.lastIndexOf('.'), name.length()).equals(ext)) {
							temp = new File(
									temp.getAbsolutePath().substring(0, temp.getAbsolutePath().lastIndexOf('.')) + ext);
						}
					}
					else {
						temp = new File(temp.getAbsolutePath() + ext);
					}
					final File currentFile = temp;
					if (temp.exists()) {
						final Object[] options = { "Overwrite", "Cancel" };
						final int n = JOptionPane.showOptionDialog(MainFrame.frame, "Selected file already exists.",
								"Warning", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE, null, options,
								options[1]);
						if (n == 1) {
							fc.setSelectedFile(null);
							return false;
						}
					}
					profile.setPath(currentFile.getParent());
					fileCallback.accept(currentFile);
				}
				else {
					JOptionPane.showMessageDialog(this,
							"You tried to save, but you somehow didn't select a file.\nThat is bad.");
				}
			}
			fc.setSelectedFile(null);
			return true;
		}
		catch (final Exception exc) {
			ExceptionPopup.display(exc);
		}
		refreshController();
		return false;
	}

	private void onClickSave() {
		try {
			if (currentMDL() != null) {
				currentMDL().saveFile(prefs.isAlwaysUseMinimalMatricesInHD());
				profile.setPath(currentMDL().getFile().getParent());
				// currentMDLDisp().resetBeenSaved();
				// TODO reset been saved
			}
		}
		catch (final Exception exc) {
			ExceptionPopup.display(exc);
		}
		refreshController();
	}

	private void onClickOpen() {
		fc.setDialogTitle("Open");
		final EditableModel current = currentMDL();
		if ((current != null) && !current.isTemp() && (current.getFile() != null)) {
			fc.setCurrentDirectory(current.getFile().getParentFile());
		}
		else if (profile.getPath() != null) {
			fc.setCurrentDirectory(new File(profile.getPath()));
		}

		final int returnValue = fc.showOpenDialog(this);

		if (returnValue == JFileChooser.APPROVE_OPTION) {
			openFile(fc.getSelectedFile());
		}

		fc.setSelectedFile(null);

		// //Special thanks to the JWSFileChooserDemo from oracle's Java
		// tutorials, from which many ideas were borrowed for the following
		// FileOpenService fos = null;
		// FileContents fileContents = null;
		//
		// try
		// {
		// fos =
		// (FileOpenService)ServiceManager.lookup("javax.jnlp.FileOpenService");
		// }
		// catch (UnavailableServiceException exc )
		// {
		//
		// }
		//
		// if( fos != null )
		// {
		// try
		// {
		// fileContents = fos.openFileDialog(null, null);
		// }
		// catch (Exception exc )
		// {
		// JOptionPane.showMessageDialog(this,"Opening command failed:
		// "+exc.getLocalizedMessage());
		// }
		// }
		//
		// if( fileContents != null)
		// {
		// try
		// {
		// fileContents.getName();
		// }
		// catch (IOException exc)
		// {
		// JOptionPane.showMessageDialog(this,"Problem opening file:
		// "+exc.getLocalizedMessage());
		// }
		// }
	}

	private void newModel() {
		final JPanel newModelPanel = new JPanel();
		newModelPanel.setLayout(new MigLayout());
		newModelPanel.add(new JLabel("Model Name: "), "cell 0 0");
		final JTextField newModelNameField = new JTextField("MrNew", 25);
		newModelPanel.add(newModelNameField, "cell 1 0");
		final JRadioButton createEmptyButton = new JRadioButton("Create Empty", true);
		newModelPanel.add(createEmptyButton, "cell 0 1");
		final JRadioButton createPlaneButton = new JRadioButton("Create Plane");
		newModelPanel.add(createPlaneButton, "cell 0 2");
		final JRadioButton createBoxButton = new JRadioButton("Create Box");
		newModelPanel.add(createBoxButton, "cell 0 3");
		final ButtonGroup buttonGroup = new ButtonGroup();
		buttonGroup.add(createBoxButton);
		buttonGroup.add(createPlaneButton);
		buttonGroup.add(createEmptyButton);

		final int userDialogResult = JOptionPane.showConfirmDialog(this, newModelPanel, "New Model",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		if (userDialogResult == JOptionPane.OK_OPTION) {
			final EditableModel mdl = new EditableModel(newModelNameField.getText());
			if (createBoxButton.isSelected()) {
				final SpinnerNumberModel sModel = new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1);
				final JSpinner spinner = new JSpinner(sModel);
				final int userChoice = JOptionPane.showConfirmDialog(this, spinner, "Box: Choose Segments",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (userChoice != JOptionPane.OK_OPTION) {
					return;
				}
				ModelUtils.createBox(mdl, new Vertex(64, 64, 128), new Vertex(-64, -64, 0),
						((Number) spinner.getValue()).intValue());
			}
			else if (createPlaneButton.isSelected()) {
				final SpinnerNumberModel sModel = new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1);
				final JSpinner spinner = new JSpinner(sModel);
				final int userChoice = JOptionPane.showConfirmDialog(this, spinner, "Plane: Choose Segments",
						JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
				if (userChoice != JOptionPane.OK_OPTION) {
					return;
				}
				ModelUtils.createGroundPlane(mdl, new Vertex(64, 64, 0), new Vertex(-64, -64, 0),
						((Number) spinner.getValue()).intValue());
			}
			final ModelPanel temp = new ModelPanel(this, mdl, prefs, MainPanel.this, selectionItemTypeGroup,
					selectionModeGroup, modelStructureChangeListener, coordDisplayListener, viewportTransferHandler,
					activeViewportWatcher, RMSIcons.MDLIcon, false, textureExporter, animationModeDeleteListener);
			loadModel(true, true, temp);
		}

	}

	private GameObject fetchUnit() {
		final GameObject choice = UnitOptionPane.show(this);
		if (choice != null) {

		}
		else {
			return null;
		}

		String filepath = choice.getField("file");

		try {
			filepath = convertPathToMDX(filepath);
			// modelDisp = new MDLDisplay(toLoad, null);
		}
		catch (final Exception exc) {
			exc.printStackTrace();
			// bad model!
			JOptionPane.showMessageDialog(MainFrame.frame, "The chosen model could not be used.", "Program Error",
					JOptionPane.ERROR_MESSAGE);
			return null;
		}
		return choice;
	}

	private String convertPathToMDX(String filepath) {
		if (filepath.endsWith(".mdl")) {
			filepath = filepath.replace(".mdl", ".mdx");
		}
		else if (!filepath.endsWith(".mdx")) {
			filepath = filepath.concat(".mdx");
		}
		return filepath;
	}

	private ModelOptionPane.ModelElement fetchModel() {
		final ModelOptionPane.ModelElement model = ModelOptionPane.showAndLogIcon(this);
		if (model == null) {
			return null;
		}
		String filepath = model.getFilepath();
		if (filepath != null) {

		}
		else {
			return null;
		}
		try {
			filepath = convertPathToMDX(filepath);
		}
		catch (final Exception exc) {
			exc.printStackTrace();
			// bad model!
			JOptionPane.showMessageDialog(MainFrame.frame, "The chosen model could not be used.", "Program Error",
					JOptionPane.ERROR_MESSAGE);
			return null;
		}
		return model;
	}

	private MutableGameObject fetchObject() {
		final BetterUnitEditorModelSelector selector = new BetterUnitEditorModelSelector(getUnitData(),
				getUnitEditorSettings());
		final int x = JOptionPane.showConfirmDialog(this, selector, "Object Editor - Select Unit",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		final MutableGameObject choice = selector.getSelection();
		if ((choice == null) || (x != JOptionPane.OK_OPTION)) {
			return null;
		}

		String filepath = choice.getFieldAsString(UnitFields.MODEL_FILE, 0);

		try {
			filepath = convertPathToMDX(filepath);
		}
		catch (final Exception exc) {
			exc.printStackTrace();
			// bad model!
			JOptionPane.showMessageDialog(MainFrame.frame, "The chosen model could not be used.", "Program Error",
					JOptionPane.ERROR_MESSAGE);
			return null;
		}
		return choice;
	}

	private void addSingleAnimation(final EditableModel current, final EditableModel animationSourceModel) {
		Animation choice = null;
		choice = (Animation) JOptionPane.showInputDialog(this, "Choose an animation!", "Add Animation",
				JOptionPane.QUESTION_MESSAGE, null, animationSourceModel.getAnims().toArray(),
				animationSourceModel.getAnims().get(0));
		if (choice == null) {
			JOptionPane.showMessageDialog(this, "Bad choice. No animation added.");
			return;
		}
		final Animation visibilitySource = (Animation) JOptionPane.showInputDialog(this,
				"Which animation from THIS model to copy visiblity from?", "Add Animation",
				JOptionPane.QUESTION_MESSAGE, null, current.getAnims().toArray(), current.getAnims().get(0));
		if (visibilitySource == null) {
			JOptionPane.showMessageDialog(this, "No visibility will be copied.");
		}
		final List<Animation> animationsAdded = current.addAnimationsFrom(animationSourceModel,
				Collections.singletonList(choice));
		for (final Animation anim : animationsAdded) {
			current.copyVisibility(visibilitySource, anim);
		}
		JOptionPane.showMessageDialog(this, "Added " + animationSourceModel.getName() + "'s " + choice.getName()
				+ " with " + visibilitySource.getName() + "'s visibility  OK!");
		modelStructureChangeListener.animationsAdded(animationsAdded);
	}

	private interface OpenViewGetter {
		View getView();
	}

	private final class OpenViewAction extends AbstractAction {
		private final OpenViewGetter openViewGetter;

		private OpenViewAction(final String name, final OpenViewGetter openViewGetter) {
			super(name);
			this.openViewGetter = openViewGetter;
		}

		@Override
		public void actionPerformed(final ActionEvent e) {
			final View view = openViewGetter.getView();
			if ((view.getTopLevelAncestor() == null) || !view.getTopLevelAncestor().isVisible()) {
				final FloatingWindow createFloatingWindow = rootWindow.createFloatingWindow(rootWindow.getLocation(),
						new Dimension(640, 480), view);
				createFloatingWindow.getTopLevelAncestor().setVisible(true);
			}
		}
	}

	private interface ModelReference {
		EditableModel getModel();
	}

	private final class ModelStructureChangeListenerImplementation implements ModelStructureChangeListener {
		private final ModelReference modelReference;

		public ModelStructureChangeListenerImplementation(final ModelReference modelReference) {
			this.modelReference = modelReference;
		}

		public ModelStructureChangeListenerImplementation(final EditableModel model) {
			modelReference = new ModelReference() {
				@Override
				public EditableModel getModel() {
					return model;
				}
			};
		}

		@Override
		public void nodesRemoved(final List<IdObject> nodes) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final IdObject geoset : nodes) {
					display.getModelViewManager().makeIdObjectNotVisible(geoset);
				}
				reloadGeosetManagers(display);
			}
		}

		@Override
		public void nodesAdded(final List<IdObject> nodes) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final IdObject geoset : nodes) {
					display.getModelViewManager().makeIdObjectVisible(geoset);
				}
				reloadGeosetManagers(display);
				display.getEditorRenderModel().refreshFromEditor(animatedRenderEnvironment,
						currentModelPanel().getPerspArea().getViewport().getViewerCamera(),
						display.getPerspArea().getViewport());
				display.getAnimationViewer().reload();
			}
		}

		@Override
		public void geosetsRemoved(final List<Geoset> geosets) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final Geoset geoset : geosets) {
					display.getModelViewManager().makeGeosetNotEditable(geoset);
					display.getModelViewManager().makeGeosetNotVisible(geoset);
				}
				reloadGeosetManagers(display);
			}
		}

		@Override
		public void geosetsAdded(final List<Geoset> geosets) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final Geoset geoset : geosets) {
					display.getModelViewManager().makeGeosetEditable(geoset);
					// display.getModelViewManager().makeGeosetVisible(geoset);
				}
				reloadGeosetManagers(display);
			}
		}

		@Override
		public void camerasAdded(final List<Camera> cameras) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				display.getCameraController().reload();
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final Camera camera : cameras) {
					display.getModelViewManager().makeCameraVisible(camera);
					// display.getModelViewManager().makeGeosetVisible(geoset);
				}
				reloadGeosetManagers(display);

				if (cameras.size() > 0) {
					display.getCameraController().setCurrentCamera(cameras.get(cameras.size() - 1));
				}
			}
		}

		@Override
		public void camerasRemoved(final List<Camera> cameras) {
			// Tell program to set visibility after import
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				display.getCameraController().reload();
				// display.setBeenSaved(false); // we edited the model
				// TODO notify been saved system, wherever that moves to
				for (final Camera camera : cameras) {
					display.getModelViewManager().makeCameraNotVisible(camera);
					// display.getModelViewManager().makeGeosetVisible(geoset);
				}
				reloadGeosetManagers(display);
			}
		}

		@Override
		public void timelineAdded(final TimelineContainer node, final AnimFlag timeline) {

		}

		@Override
		public void keyframeAdded(final TimelineContainer node, final AnimFlag timeline, final int trackTime) {
			timeSliderPanel.revalidateKeyframeDisplay();
		}

		@Override
		public void timelineRemoved(final TimelineContainer node, final AnimFlag timeline) {

		}

		@Override
		public void keyframeRemoved(final TimelineContainer node, final AnimFlag timeline, final int trackTime) {
			timeSliderPanel.revalidateKeyframeDisplay();
		}

		@Override
		public void animationsAdded(final List<Animation> animation) {
			currentModelPanel().getAnimationViewer().reload();
			currentModelPanel().getAnimationController().reload();
			creatorPanel.reloadAnimationList();
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}

		@Override
		public void animationsRemoved(final List<Animation> animation) {
			currentModelPanel().getAnimationViewer().reload();
			currentModelPanel().getAnimationController().reload();
			creatorPanel.reloadAnimationList();
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}

		@Override
		public void texturesChanged() {
			final ModelPanel modelPanel = currentModelPanel();
			if (modelPanel != null) {
				modelPanel.getAnimationViewer().reloadAllTextures();
				modelPanel.getPerspArea().reloadAllTextures();
			}
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}

		@Override
		public void headerChanged() {
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}

		@Override
		public void animationParamsChanged(final Animation animation) {
			currentModelPanel().getAnimationViewer().reload();
			currentModelPanel().getAnimationController().reload();
			creatorPanel.reloadAnimationList();
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}

		@Override
		public void globalSequenceLengthChanged(final int index, final Integer newLength) {
			currentModelPanel().getAnimationViewer().reload();
			currentModelPanel().getAnimationController().reload();
			creatorPanel.reloadAnimationList();
			final ModelPanel display = displayFor(modelReference.getModel());
			if (display != null) {
				reloadComponentBrowser(display);
			}
		}
	}

	private final class RepaintingModelStateListener implements ModelViewStateListener {
		private final JComponent component;

		public RepaintingModelStateListener(final JComponent component) {
			this.component = component;
		}

		@Override
		public void idObjectVisible(final IdObject bone) {
			component.repaint();
		}

		@Override
		public void idObjectNotVisible(final IdObject bone) {
			component.repaint();
		}

		@Override
		public void highlightGeoset(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void geosetVisible(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void geosetNotVisible(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void geosetNotEditable(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void geosetEditable(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void cameraVisible(final Camera camera) {
			component.repaint();
		}

		@Override
		public void cameraNotVisible(final Camera camera) {
			component.repaint();
		}

		@Override
		public void unhighlightGeoset(final Geoset geoset) {
			component.repaint();
		}

		@Override
		public void highlightNode(final IdObject node) {
			component.repaint();
		}

		@Override
		public void unhighlightNode(final IdObject node) {
			component.repaint();
		}
	}

	class RecentItem extends JMenuItem {
		public RecentItem(final String what) {
			super(what);
		}

		String filepath;
	}

	class RecentFetchItem extends JMenuItem {
		public RecentFetchItem(final RecentFetch what) {
			super(what.getName());
		}

		RecentFetch fetchInfo;
	}

	public void updateRecent() {
		final SaveProfile saveProfile = SaveProfile.get();
		final List<String> recent = saveProfile.getRecent();
		for (final RecentItem recentItem : recentItems) {
			recentMenu.remove(recentItem);
		}
		recentItems.clear();
		for (int i = 0; i < recent.size(); i++) {
			final String fp = recent.get(recent.size() - i - 1);
			if ((recentItems.size() <= i) || (recentItems.get(i).filepath != fp)) {
				// String[] bits = recent.get(i).split("/");

				final RecentItem item = new RecentItem(new File(fp).getName());
				item.filepath = fp;
				recentItems.add(item);
				item.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(final ActionEvent e) {

						final File currentFile = new File(item.filepath);
						profile.setPath(currentFile.getParent());
						// frontArea.clearGeosets();
						// sideArea.clearGeosets();
						// botArea.clearGeosets();
						toolsMenu.getAccessibleContext().setAccessibleDescription(
								"Allows the user to control which parts of the model are displayed for editing.");
						toolsMenu.setEnabled(true);
						SaveProfile.get().addRecent(currentFile.getPath());
						updateRecent();
						loadFile(currentFile);
					}
				});
				recentMenu.add(item, recentMenu.getItemCount() - 2);
			}
		}

		final List<RecentFetch> recentFetches = saveProfile.getRecentFetches();
		for (final RecentFetchItem recentItem : recentFetchItems) {
			recentFetchMenu.remove(recentItem);
		}
		recentFetchItems.clear();
		for (int i = 0; i < recentFetches.size(); i++) {
			final RecentFetch fp = recentFetches.get(recentFetches.size() - i - 1);
			if ((recentFetchItems.size() <= i) || !recentFetchItems.get(i).fetchInfo.equals(fp)) {
				// String[] bits = recent.get(i).split("/");

				final RecentFetchItem item = new RecentFetchItem(fp);
				item.fetchInfo = fp;
				recentFetchItems.add(item);
				item.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(final ActionEvent e) {
						switch (item.fetchInfo.getType()) {
						case UNIT: {
							final DataTable dataTable = DataTable.get();
							final Element element = dataTable.get(item.fetchInfo.getId());

							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();

							loadStreamMdxFromFetchedUnit(element);
							break;
						}
						case MODEL: {
							final ModelElement modelElement = new ModelElement(item.fetchInfo.getId(),
									item.fetchInfo.getIconPathIfAvailable());

							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();

							loadStreamMdxFromFetchedModel(modelElement);
							break;
						}
						case UNIT_BROWSER:
						case OBJECT: {
							final MutableGameObject mutableGameObject = getUnitData()
									.get(War3ID.fromString(item.fetchInfo.getId()));

							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();

							loadStreamMdxFromFetchedObject(mutableGameObject);
							break;
						}
						case DOODAD_BROWSER: {
							final MutableGameObject mutableGameObject = getDoodadData()
									.get(War3ID.fromString(item.fetchInfo.getId()));

							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();

							loadStreamMdxForEachDoodadVariation(mutableGameObject);
							break;
						}
						case MPQ_BROWSER_MDX: {
							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();
							loadFile(MpqCodebase.get().getFile(item.fetchInfo.getId()), true);
							break;
						}
						case MPQ_BROWSER_BLP: {
							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();
							loadBLPPathAsModel(item.fetchInfo.getId());
							break;
						}
						case MPQ_BROWSER_DDS: {
							toolsMenu.getAccessibleContext().setAccessibleDescription(
									"Allows the user to control which parts of the model are displayed for editing.");
							toolsMenu.setEnabled(true);
							SaveProfile.get().addRecentFetch(item.fetchInfo);
							updateRecent();
							loadBLPPathAsModel(item.fetchInfo.getId(), null, 1000);
							break;
						}
						default:
							throw new IllegalArgumentException("Unexpected value: " + item.fetchInfo.getType());
						}
					}
				});
				recentFetchMenu.add(item, recentFetchMenu.getItemCount() - 2);
			}
		}
	}

	public EditableModel currentMDL() {
		if (currentModelPanel != null) {
			return currentModelPanel.getModel();
		}
		else {
			return null;
		}
	}

	public ModelEditorManager currentMDLDisp() {
		if (currentModelPanel != null) {
			return currentModelPanel.getModelEditorManager();
		}
		else {
			return null;
		}
	}

	public ModelPanel currentModelPanel() {
		return currentModelPanel;
	}

	/**
	 * Returns the MDLDisplay associated with a given MDL, or null if one cannot be
	 * found.
	 *
	 * @param model
	 * @return
	 */
	public ModelPanel displayFor(final EditableModel model) {
		ModelPanel output = null;
		ModelView tempDisplay;
		for (final ModelPanel modelPanel : modelPanels) {
			tempDisplay = modelPanel.getModelViewManager();
			if (tempDisplay.getModel() == model) {
				output = modelPanel;
				break;
			}
		}
		return output;
	}

	public void loadFile(final File f, final boolean temporary, final boolean selectNewTab, final ImageIcon icon) {
		if (f.getPath().toLowerCase().endsWith("blp")) {
			loadBLPPathAsModel(f.getName(), f.getParentFile());
			return;
		}
		if (f.getPath().toLowerCase().endsWith("png")) {
			loadBLPPathAsModel(f.getName(), f.getParentFile());
			return;
		}
		ModelPanel temp = null;
		if (f.getPath().toLowerCase().endsWith("mdx")) {
			try (BlizzardDataInputStream in = new BlizzardDataInputStream(new FileInputStream(f))) {
				final EditableModel model = new EditableModel(MdxUtils.loadModel(in));
				model.setFileRef(f);
				temp = new ModelPanel(this, model, prefs, MainPanel.this, selectionItemTypeGroup, selectionModeGroup,
						modelStructureChangeListener, coordDisplayListener, viewportTransferHandler,
						activeViewportWatcher, icon, false, textureExporter, animationModeDeleteListener);
			}
			catch (final FileNotFoundException e) {
				e.printStackTrace();
				ExceptionPopup.display(e);
				throw new RuntimeException("Reading mdx failed");
			}
			catch (final IOException e) {
				e.printStackTrace();
				ExceptionPopup.display(e);
				throw new RuntimeException("Reading mdx failed");
			}
		}
		else if (f.getPath().toLowerCase().endsWith("obj")) {
			// final Build builder = new Build();
			// final MDLOBJBuilderInterface builder = new
			// MDLOBJBuilderInterface();
			final Build builder = new Build();
			try {
				final Parse obj = new Parse(builder, f.getPath());
				temp = new ModelPanel(this, builder.createMDL(), prefs, MainPanel.this, selectionItemTypeGroup,
						selectionModeGroup, modelStructureChangeListener, coordDisplayListener, viewportTransferHandler,
						activeViewportWatcher, icon, false, textureExporter, animationModeDeleteListener);
			}
			catch (final FileNotFoundException e) {
				ExceptionPopup.display(e);
				e.printStackTrace();
			}
			catch (final IOException e) {
				ExceptionPopup.display(e);
				e.printStackTrace();
			}
		}
		else {
			temp = new ModelPanel(this, EditableModel.read(f), prefs, MainPanel.this, selectionItemTypeGroup,
					selectionModeGroup, modelStructureChangeListener, coordDisplayListener, viewportTransferHandler,
					activeViewportWatcher, icon, false, textureExporter, animationModeDeleteListener);
			temp.setFile(f);
		}
		loadModel(temporary, selectNewTab, temp);
	}

	public void loadStreamMdx(final InputStream f, final boolean temporary, final boolean selectNewTab,
			final ImageIcon icon) {
		ModelPanel temp = null;
		try (BlizzardDataInputStream in = new BlizzardDataInputStream(f)) {
			final EditableModel model = new EditableModel(MdxUtils.loadModel(in));
			model.setFileRef(null);
			temp = new ModelPanel(this, model, prefs, MainPanel.this, selectionItemTypeGroup, selectionModeGroup,
					modelStructureChangeListener, coordDisplayListener, viewportTransferHandler, activeViewportWatcher,
					icon, false, textureExporter, animationModeDeleteListener);
		}
		catch (final FileNotFoundException e) {
			e.printStackTrace();
			ExceptionPopup.display(e);
			throw new RuntimeException("Reading mdx failed");
		}
		catch (final IOException e) {
			e.printStackTrace();
			ExceptionPopup.display(e);
			throw new RuntimeException("Reading mdx failed");
		}
		loadModel(temporary, selectNewTab, temp);
	}

	public void loadBLPPathAsModel(final String filepath) {
		loadBLPPathAsModel(filepath, null);
	}

	public void loadBLPPathAsModel(final String filepath, final File workingDirectory) {
		loadBLPPathAsModel(filepath, workingDirectory, 800);
	}

	public void loadBLPPathAsModel(final String filepath, final File workingDirectory, final int version) {
		final EditableModel blankTextureModel = new EditableModel(filepath.substring(filepath.lastIndexOf('\\') + 1));
		blankTextureModel.setFormatVersion(version);
		if (workingDirectory != null) {
			blankTextureModel.setFileRef(new File(workingDirectory.getPath() + "/" + filepath + ".mdl"));
		}
		final Geoset newGeoset = new Geoset();
		final Layer layer = new Layer("Blend", new Bitmap(filepath));
		layer.add("Unshaded");
		final Material material = new Material(layer);
		newGeoset.setMaterial(material);
		final BufferedImage bufferedImage = material.getBufferedImage(blankTextureModel.getWrappedDataSource());
		final int textureWidth = bufferedImage.getWidth();
		final int textureHeight = bufferedImage.getHeight();
		final float aspectRatio = textureWidth / (float) textureHeight;

		final int displayWidth = (int) (aspectRatio > 1 ? 128 : 128 * aspectRatio);
		final int displayHeight = (int) (aspectRatio < 1 ? 128 : 128 / aspectRatio);

		final int groundOffset = aspectRatio > 1 ? (128 - displayHeight) / 2 : 0;
		final GeosetVertex upperLeft = new GeosetVertex(0, displayWidth / 2, displayHeight + groundOffset,
				new Normal(0, 0, 1));
		final TVertex upperLeftTVert = new TVertex(1, 0);
		upperLeft.addTVertex(upperLeftTVert);
		newGeoset.add(upperLeft);
		upperLeft.setGeoset(newGeoset);

		final GeosetVertex upperRight = new GeosetVertex(0, -displayWidth / 2, displayHeight + groundOffset,
				new Normal(0, 0, 1));
		newGeoset.add(upperRight);
		final TVertex upperRightTVert = new TVertex(0, 0);
		upperRight.addTVertex(upperRightTVert);
		upperRight.setGeoset(newGeoset);

		final GeosetVertex lowerLeft = new GeosetVertex(0, displayWidth / 2, groundOffset, new Normal(0, 0, 1));
		newGeoset.add(lowerLeft);
		final TVertex lowerLeftTVert = new TVertex(1, 1);
		lowerLeft.addTVertex(lowerLeftTVert);
		lowerLeft.setGeoset(newGeoset);

		final GeosetVertex lowerRight = new GeosetVertex(0, -displayWidth / 2, groundOffset, new Normal(0, 0, 1));
		newGeoset.add(lowerRight);
		final TVertex lowerRightTVert = new TVertex(0, 1);
		lowerRight.addTVertex(lowerRightTVert);
		lowerRight.setGeoset(newGeoset);

		newGeoset.add(new Triangle(upperLeft, upperRight, lowerLeft));
		newGeoset.add(new Triangle(upperRight, lowerRight, lowerLeft));
		blankTextureModel.add(newGeoset);
		blankTextureModel.add(new Animation("Stand", 0, 1000));
		final Camera blpCam = new Camera("Camera01",
				new Vertex(displayWidth * 2, 0, groundOffset + (displayHeight / 2)),
				new Vertex(0, 0, groundOffset + (displayHeight / 2)), 0.75f, 1000f, 8f);
		blankTextureModel.add(blpCam);
		blankTextureModel.doSavePreps(prefs.isAlwaysUseMinimalMatricesInHD());

		final ModelPanel modelPanel = new ModelPanel(MainPanel.this, blankTextureModel, prefs, MainPanel.this,
				selectionItemTypeGroup, selectionModeGroup, modelStructureChangeListener, coordDisplayListener,
				viewportTransferHandler, activeViewportWatcher, RMSIcons.orangeIcon, true, textureExporter,
				animationModeDeleteListener);
		loadModel(workingDirectory == null, true, modelPanel);
		modelPanel.getCameraController().setCurrentCamera(blpCam);
	}

	public void loadModel(final boolean temporary, final boolean selectNewTab, final ModelPanel temp) {
		if (temporary) {
			temp.getModelViewManager().getModel().setTemp(true);
		}
		final ModelPanel modelPanel = temp;
		// temp.getRootWindow().addMouseListener(new MouseAdapter() {
		// @Override
		// public void mouseEntered(final MouseEvent e) {
		// currentModelPanel = ModelPanel;
		// geoControl.setViewportView(currentModelPanel.getModelViewManagingTree());
		// geoControl.repaint();
		// }
		// });
		final JMenuItem menuItem = new JMenuItem(temp.getModel().getName());
		menuItem.setIcon(temp.getIcon());
		windowMenu.add(menuItem);
		menuItem.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(final ActionEvent e) {
				setCurrentModel(modelPanel);
			}
		});
		temp.setJMenuItem(menuItem);
		temp.getModelViewManager().addStateListener(new RepaintingModelStateListener(MainPanel.this));
		temp.changeActivity(currentActivity);

		if (geoControl == null) {
			geoControl = new JScrollPane(temp.getModelViewManagingTree());
			viewportControllerWindowView.setComponent(geoControl);
			viewportControllerWindowView.repaint();
			geoControlModelData = new JScrollPane(temp.getModelComponentBrowserTree());
			modelDataView.setComponent(geoControlModelData);
			modelComponentView.setComponent(temp.getComponentsPanel());
			modelDataView.repaint();
			tracksView.setComponent(temp.getTracksEditorPanel());
		}
		addTabForView(temp, selectNewTab);
		modelPanels.add(temp);

		// tabbedPane.addTab(f.getName().split("\\.")[0], icon, temp, f.getPath());
		// if (selectNewTab) {
		// tabbedPane.setSelectedComponent(temp);
		// }
		if (temporary) {
			temp.getModelViewManager().getModel().setFileRef(null);
		}
		// }
		// }).start();
		toolsMenu.setEnabled(true);

		if (selectNewTab && (prefs.getQuickBrowse() != null) && prefs.getQuickBrowse()) {
			for (int i = modelPanels.size() - 2; i >= 0; i--) {
				final ModelPanel openModelPanel = modelPanels.get(i);
				if (openModelPanel.getUndoManager().isRedoListEmpty()
						&& openModelPanel.getUndoManager().isUndoListEmpty()) {
					if (openModelPanel.close(this)) {
						modelPanels.remove(openModelPanel);
						windowMenu.remove(openModelPanel.getMenuItem());
					}
				}
			}
		}
	}

	public void addTabForView(final ModelPanel view, final boolean selectNewTab) {
		// modelTabStringViewMap.addView(view);
		// final DockingWindow previousWindow = modelTabWindow.getWindow();
		// final TabWindow tabWindow = previousWindow instanceof TabWindow ? (TabWindow)
		// previousWindow : new
		// TabWindow();
		// DockingWindow selectedWindow = null;
		// if (previousWindow == tabWindow) {
		// selectedWindow = tabWindow.getSelectedWindow();
		// }
		// if (previousWindow != null && tabWindow != previousWindow) {
		// tabWindow.addTab(previousWindow);
		// }
		// tabWindow.addTab(view);
		// if (selectedWindow != null) {
		// tabWindow.setSelectedTab(tabWindow.getChildWindowIndex(selectNewTab ? view :
		// selectedWindow));
		// }
		// modelTabWindow.setWindow(tabWindow);
		if (selectNewTab) {
			view.getMenuItem().doClick();
		}
	}

	public void setCurrentModel(final ModelPanel modelContextManager) {
		currentModelPanel = modelContextManager;
		if (currentModelPanel == null) {
			final JPanel jPanel = new JPanel();
			jPanel.add(new JLabel("..."));
			viewportControllerWindowView.setComponent(jPanel);
			geoControl = null;
			frontView.setComponent(new JPanel());
			bottomView.setComponent(new JPanel());
			leftView.setComponent(new JPanel());
			perspectiveView.setComponent(new JPanel());
			previewView.setComponent(new JPanel());
			mdlEditorTextArea.setText("// empty");
			animationControllerView.setComponent(new JPanel());
			cameraControllerView.setComponent(new JPanel());
			refreshAnimationModeState();
			timeSliderPanel.setUndoManager(null, animatedRenderEnvironment);
			timeSliderPanel.setModelView(null);
			creatorPanel.setModelEditorManager(null);
			creatorPanel.setCurrentModel(null);
			creatorPanel.setUndoManager(null);
			modelComponentView.setComponent(new JPanel());
			geoControlModelData = null;
			tracksView.setComponent(new JPanel());
		}
		else {
			geoControl.setViewportView(currentModelPanel.getModelViewManagingTree());
			geoControl.repaint();

			frontView.setComponent(modelContextManager.getFrontArea());
			bottomView.setComponent(modelContextManager.getBotArea());
			leftView.setComponent(modelContextManager.getSideArea());
			perspectiveView.setComponent(modelContextManager.getPerspArea());
			previewView.setComponent(modelContextManager.getAnimationViewer());
			if ((prefs.getAutoPopulateMdlTextEditor() == null) || prefs.getAutoPopulateMdlTextEditor()) {
				loadMDLText(modelContextManager);
			}
			else {
				mdlEditorTextArea.setText(
						"// click on \"Refresh\" to populate this UI.\n// If you want to populate this view automatically, you can do so in the preferences window\n// (but it may degrade performance).");

			}
			animationControllerView.setComponent(modelContextManager.getAnimationController());
			cameraControllerView.setComponent(modelContextManager.getCameraController());
			refreshAnimationModeState();
			timeSliderPanel.setUndoManager(currentModelPanel.getUndoManager(), animatedRenderEnvironment);
			timeSliderPanel.setModelView(currentModelPanel.getModelViewManager());
			creatorPanel.setModelEditorManager(currentModelPanel.getModelEditorManager());
			creatorPanel.setCurrentModel(currentModelPanel.getModelViewManager());
			creatorPanel.setUndoManager(currentModelPanel.getUndoManager());

			geoControlModelData.setViewportView(currentModelPanel.getModelComponentBrowserTree());

			modelComponentView.setComponent(currentModelPanel.getComponentsPanel());
			geoControlModelData.repaint();
			currentModelPanel.getModelComponentBrowserTree().reloadFromModelView();

			tracksView.setComponent(currentModelPanel.getTracksEditorPanel());
			currentModelPanel.getTracksEditorPanel().reloadFromModelView();
		}
		activeViewportWatcher.viewportChanged(null);
		timeSliderPanel.revalidateKeyframeDisplay();
	}

	private void loadMDLText(final ModelPanel modelContextManager) {
		final ByteArrayOutputStream outStream = new ByteArrayOutputStream();
		modelContextManager.getModel().printTo(outStream, prefs.isAlwaysUseMinimalMatricesInHD());
		mdlEditorTextArea.setText(new String(outStream.toByteArray()));
		mdlEditorTextArea.setSelectionStart(0);
		mdlEditorTextArea.setSelectionEnd(0);
	}

	public void loadFile(final File f, final boolean temporary) {
		loadFile(f, temporary, true, RMSIcons.MDLIcon);
	}

	public void loadFile(final File f) {
		loadFile(f, false);
	}

	public void openFile(final File f) {
		final File currentFile = f;
		profile.setPath(currentFile.getParent());
		// frontArea.clearGeosets();
		// sideArea.clearGeosets();
		// botArea.clearGeosets();
		toolsMenu.getAccessibleContext().setAccessibleDescription(
				"Allows the user to control which parts of the model are displayed for editing.");
		toolsMenu.setEnabled(true);
		SaveProfile.get().addRecent(currentFile.getPath());
		updateRecent();
		loadFile(currentFile);
	}

	public void importFile(final File f) {
		final EditableModel currentModel = currentMDL();
		if (currentModel != null) {
			importFile(EditableModel.read(f));
		}
	}

	public void importFile(final EditableModel model) {
		final EditableModel currentModel = currentMDL();
		if (currentModel != null) {
			importPanel = new ImportPanel(currentModel, model, prefs);
			importPanel.setCallback(new ModelStructureChangeListenerImplementation(new ModelReference() {
				private final EditableModel model = currentMDL();

				@Override
				public EditableModel getModel() {
					return model;
				}
			}));

		}
	}

	public String incName(final String name) {
		String output = name;

		int depth = 1;
		boolean continueLoop = true;
		while (continueLoop) {
			char c = '0';
			try {
				c = output.charAt(output.length() - depth);
			}
			catch (final IndexOutOfBoundsException e) {
				// c remains '0'
				continueLoop = false;
			}
			for (char n = '0'; (n < '9') && continueLoop; n++) {
				// JOptionPane.showMessageDialog(null,"checking "+c+" against
				// "+n);
				if (c == n) {
					char x = c;
					x++;
					output = output.substring(0, output.length() - depth) + x
							+ output.substring((output.length() - depth) + 1);
					continueLoop = false;
				}
			}
			if (c == '9') {
				output = output.substring(0, output.length() - depth) + 0
						+ output.substring((output.length() - depth) + 1);
			}
			else if (continueLoop) {
				output = output.substring(0, (output.length() - depth) + 1) + 1
						+ output.substring((output.length() - depth) + 1);
				continueLoop = false;
			}
			depth++;
		}
		if (output == null) {
			output = "name error";
		}
		else if (output.equals(name)) {
			output = output + "_edit";
		}

		return output;
	}

	public void nullmodelFile() {
		final EditableModel currentMDL = currentMDL();
		if (currentMDL != null) {
			final EditableModel newModel = new EditableModel();
			newModel.copyHeaders(currentMDL);
			if (newModel.getFileRef() == null) {
				newModel.setFileRef(
						new File(System.getProperty("java.io.tmpdir") + "MatrixEaterExtract/matrixeater_anonymousMDL",
								"" + (int) (Math.random() * Integer.MAX_VALUE) + ".mdl"));
			}
			while (newModel.getFile().exists()) {
				newModel.setFileRef(
						new File(currentMDL.getFile().getParent() + "/" + incName(newModel.getName()) + ".mdl"));
			}
			final EditableModel sourceModel = EditableModel.deepClone(currentMDL, "CurrentModel");
			importPanel = new ImportPanel(newModel, sourceModel, prefs);

			final Thread watcher = new Thread(new Runnable() {
				@Override
				public void run() {
					while (importPanel.getParentFrame().isVisible()
							&& (!importPanel.importStarted() || importPanel.importEnded())) {
						try {
							Thread.sleep(1);
						}
						catch (final Exception e) {
							ExceptionPopup.display("MatrixEater detected error with Java's wait function", e);
						}
					}
					// if( !importPanel.getParentFrame().isVisible() &&
					// !importPanel.importEnded() )
					// JOptionPane.showMessageDialog(null,"bad voodoo
					// "+importPanel.importSuccessful());
					// else
					// JOptionPane.showMessageDialog(null,"good voodoo
					// "+importPanel.importSuccessful());
					// if( importPanel.importSuccessful() )
					// {
					// newModel.saveFile();
					// loadFile(newModel.getFile());
					// }

					if (importPanel.importStarted()) {
						while (!importPanel.importEnded()) {
							try {
								Thread.sleep(1);
							}
							catch (final Exception e) {
								ExceptionPopup.display("MatrixEater detected error with Java's wait function", e);
							}
						}

						if (importPanel.importSuccessful()) {
							for (final FaceEffect faceFx : sourceModel.getFaceEffects()) {
								newModel.addFaceEffect(faceFx);
							}
							newModel.saveFile(prefs.isAlwaysUseMinimalMatricesInHD());
							loadFile(newModel.getFile());
						}
					}
				}
			});
			watcher.start();
		}
	}

	public void parseTriangles(final String input, final Geoset g) {
		// Loading triangles to a geoset requires verteces to be loaded first
		final String[] s = input.split(",");
		s[0] = s[0].substring(4, s[0].length());
		final int s_size = countContainsString(input, ",");
		s[s_size - 1] = s[s_size - 1].substring(0, s[s_size - 1].length() - 2);
		for (int t = 0; t < (s_size - 1); t += 3)// s[t+3].equals("")||
		{
			for (int i = 0; i < 3; i++) {
				s[t + i] = s[t + i].substring(1);
			}
			try {
				g.addTriangle(new Triangle(Integer.parseInt(s[t]), Integer.parseInt(s[t + 1]),
						Integer.parseInt(s[t + 2]), g));
			}
			catch (final NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Error: Unable to interpret information in Triangles: " + s[t]
						+ ", " + s[t + 1] + ", or " + s[t + 2]);
			}
		}
		// try
		// {
		// g.addTriangle(new Triangle(g.getVertex( Integer.parseInt(s[t])
		// ),g.getVertex( Integer.parseInt(s[t+1])),g.getVertex(
		// Integer.parseInt(s[t+2])),g) );
		// }
		// catch (NumberFormatException e)
		// {
		// JOptionPane.showMessageDialog(this,"Error: Unable to interpret
		// information in Triangles.");
		// }
	}

	public boolean doesContainString(final String a, final String b)// see if a
																	// contains
																	// b
	{
		final int l = a.length();
		for (int i = 0; i < l; i++) {
			if (a.startsWith(b, i)) {
				return true;
			}
		}
		return false;
	}

	public int countContainsString(final String a, final String b)// see if a
																	// contains
																	// b
	{
		final int l = a.length();
		int x = 0;
		for (int i = 0; i < l; i++) {
			if (a.startsWith(b, i)) {
				x++;
			}
		}
		return x;
	}

	@Override
	public void refreshUndo() {
		undo.setEnabled(undo.funcEnabled());
		redo.setEnabled(redo.funcEnabled());
	}

	public void refreshController() {
		if (geoControl != null) {
			geoControl.repaint();
		}
		if (geoControlModelData != null) {
			geoControlModelData.repaint();
		}
	}

	// @Override
	// public void mouseEntered(final MouseEvent e) {
	// refreshUndo();
	// }

	// @Override
	// public void mouseExited(final MouseEvent e) {
	// refreshUndo();
	// }

	// @Override
	// public void mousePressed(final MouseEvent e) {
	// refreshUndo();
	// }

	// @Override
	// public void mouseReleased(final MouseEvent e) {
	// refreshUndo();
	//
	// }

	// @Override
	// public void mouseClicked(final MouseEvent e) {
	// if (e.getSource() == tabbedPane && e.getButton() == MouseEvent.BUTTON3) {
	// for (int i = 0; i < tabbedPane.getTabCount(); i++) {
	// if (tabbedPane.getBoundsAt(i).contains(e.getX(), e.getY())) {
	// contextClickedTab = i;
	// contextMenu.show(tabbedPane, e.getX(), e.getY());
	// }
	// }
	// }
	// }

	// @Override
	// public void stateChanged(final ChangeEvent e) {
	// if (((ModelPanel) tabbedPane.getSelectedComponent()) != null) {
	// geoControl.setMDLDisplay(((ModelPanel)
	// tabbedPane.getSelectedComponent()).getModelViewManagingTree());
	// } else {
	// geoControl.setMDLDisplay(null);
	// }
	// }

	public void setMouseCoordDisplay(final byte dim1, final byte dim2, final double value1, final double value2) {
		for (int i = 0; i < mouseCoordDisplay.length; i++) {
			mouseCoordDisplay[i].setText("");
		}
		mouseCoordDisplay[dim1].setText((float) value1 + "");
		mouseCoordDisplay[dim2].setText((float) value2 + "");
	}

	private class UndoMenuItem extends JMenuItem {
		public UndoMenuItem(final String text) {
			super(text);
		}

		@Override
		public String getText() {
			if (funcEnabled()) {
				return "Undo " + currentModelPanel().getUndoManager().getUndoText();// +"
																					// Ctrl+Z";
			}
			else {
				return "Can't undo";// +" Ctrl+Z";
			}
		}

		public boolean funcEnabled() {
			try {
				return !currentModelPanel().getUndoManager().isUndoListEmpty();
			}
			catch (final NullPointerException e) {
				return false;
			}
		}
	}

	private class RedoMenuItem extends JMenuItem {
		public RedoMenuItem(final String text) {
			super(text);
		}

		@Override
		public String getText() {
			if (funcEnabled()) {
				return "Redo " + currentModelPanel().getUndoManager().getRedoText();// +"
																					// Ctrl+Y";
			}
			else {
				return "Can't redo";// +" Ctrl+Y";
			}
		}

		public boolean funcEnabled() {
			try {
				return !currentModelPanel().getUndoManager().isRedoListEmpty();
			}
			catch (final NullPointerException e) {
				return false;
			}
		}
	}

	public boolean closeAll() {
		boolean success = true;
		final Iterator<ModelPanel> iterator = modelPanels.iterator();
		boolean closedCurrentPanel = false;
		ModelPanel lastUnclosedModelPanel = null;
		while (iterator.hasNext()) {
			final ModelPanel panel = iterator.next();
			if (success = panel.close(this)) {
				windowMenu.remove(panel.getMenuItem());
				iterator.remove();
				if (panel == currentModelPanel) {
					closedCurrentPanel = true;
				}
			}
			else {
				lastUnclosedModelPanel = panel;
				break;
			}
		}
		if (closedCurrentPanel) {
			setCurrentModel(lastUnclosedModelPanel);
		}
		return success;
	}

	public boolean closeOthers(final ModelPanel panelToKeepOpen) {
		boolean success = true;
		final Iterator<ModelPanel> iterator = modelPanels.iterator();
		boolean closedCurrentPanel = false;
		ModelPanel lastUnclosedModelPanel = null;
		while (iterator.hasNext()) {
			final ModelPanel panel = iterator.next();
			if (panel == panelToKeepOpen) {
				lastUnclosedModelPanel = panel;
				continue;
			}
			if (success = panel.close(this)) {
				windowMenu.remove(panel.getMenuItem());
				iterator.remove();
				if (panel == currentModelPanel) {
					closedCurrentPanel = true;
				}
			}
			else {
				lastUnclosedModelPanel = panel;
				break;
			}
		}
		if (closedCurrentPanel) {
			setCurrentModel(lastUnclosedModelPanel);
		}
		return success;
	}

	protected void repaintSelfAndChildren(final ModelPanel mpanel) {
		repaint();
		geoControl.repaint();
		geoControlModelData.repaint();
		mpanel.repaintSelfAndRelatedChildren();
	}

	private final TextureExporterImpl textureExporter = new TextureExporterImpl();
	private RSyntaxTextArea mdlEditorTextArea;
	private JTextField mdlTextSearchField;

	public final class TextureExporterImpl implements TextureExporter {
		public JFileChooser getFileChooser() {
			return exportTextureDialog;
		}

		@Override
		public void showOpenDialog(final String suggestedName, final TextureExporterClickListener fileHandler,
				final Component parent) {
			if (exportTextureDialog.getCurrentDirectory() == null) {
				final EditableModel current = currentMDL();
				if ((current != null) && !current.isTemp() && (current.getFile() != null)) {
					fc.setCurrentDirectory(current.getFile().getParentFile());
				}
				else if (profile.getPath() != null) {
					fc.setCurrentDirectory(new File(profile.getPath()));
				}
			}
			if (exportTextureDialog.getCurrentDirectory() == null) {
				exportTextureDialog.setSelectedFile(
						new File(exportTextureDialog.getCurrentDirectory() + File.separator + suggestedName));
			}
			final int showOpenDialog = exportTextureDialog.showOpenDialog(parent);
			if (showOpenDialog == JFileChooser.APPROVE_OPTION) {
				final File file = exportTextureDialog.getSelectedFile();
				if (file != null) {
					fileHandler.onClickOK(file, exportTextureDialog.getFileFilter());
				}
				else {
					JOptionPane.showMessageDialog(parent, "No import file was specified");
				}
			}
		}

		@Override
		public void exportTexture(final String suggestedName, final TextureExporterClickListener fileHandler,
				final Component parent) {

			if (exportTextureDialog.getCurrentDirectory() == null) {
				final EditableModel current = currentMDL();
				if ((current != null) && !current.isTemp() && (current.getFile() != null)) {
					fc.setCurrentDirectory(current.getFile().getParentFile());
				}
				else if (profile.getPath() != null) {
					fc.setCurrentDirectory(new File(profile.getPath()));
				}
			}
			if (exportTextureDialog.getCurrentDirectory() == null) {
				exportTextureDialog.setSelectedFile(
						new File(exportTextureDialog.getCurrentDirectory() + File.separator + suggestedName));
			}

			final int x = exportTextureDialog.showSaveDialog(parent);
			if (x == JFileChooser.APPROVE_OPTION) {
				final File file = exportTextureDialog.getSelectedFile();
				if (file != null) {
					try {
						if (file.getName().lastIndexOf('.') >= 0) {
							fileHandler.onClickOK(file, exportTextureDialog.getFileFilter());
						}
						else {
							JOptionPane.showMessageDialog(parent, "No file type was specified");
						}
					}
					catch (final Exception e2) {
						ExceptionPopup.display(e2);
						e2.printStackTrace();
					}
				}
				else {
					JOptionPane.showMessageDialog(parent, "No output file was specified");
				}
			}
		}

	}

	@Override
	public void save(final EditableModel model) {
		if (model.getFile() != null) {
			model.saveFile(prefs.isAlwaysUseMinimalMatricesInHD());
		}
		else {
			onClickSaveAs(model, defaultFileSaveAsCallback);
		}
	}

	private Component getFocusedComponent() {
		final KeyboardFocusManager kfm = KeyboardFocusManager.getCurrentKeyboardFocusManager();
		final Component focusedComponent = kfm.getFocusOwner();
		return focusedComponent;
	}

	private boolean focusedComponentNeedsTyping(final Component focusedComponent) {
		return (focusedComponent instanceof JTextArea) || (focusedComponent instanceof JTextField);
	}

	private void mdlEditorFindNext() {
		try {
			final int selectionEnd = mdlEditorTextArea.getSelectionEnd();
			boolean foundMatch = false;
			final String textToFind = mdlTextSearchField.getText();
			final Document document = mdlEditorTextArea.getDocument();
			final int documentLength = document.getLength();
			final int textToFindLength = textToFind.length();
			for (int i = selectionEnd; (i < (documentLength - textToFindLength)) && !foundMatch; i++) {
				final String text = document.getText(i, textToFindLength);
				if (textToFind.equals(text)) {
					foundMatch = true;
					mdlEditorTextArea.setSelectionStart(i);
					mdlEditorTextArea.setSelectionEnd(i + textToFindLength);
					mdlEditorTextArea.requestFocus();
				}
			}
			if (!foundMatch) {
				final int result = JOptionPane.showConfirmDialog(MainPanel.this,
						"Finished searching document, continue from top?", "Find", JOptionPane.YES_NO_OPTION);
				if (result == JOptionPane.YES_OPTION) {
					for (int i = 0; (i < selectionEnd) && !foundMatch; i++) {
						final String text = document.getText(i, textToFindLength);
						if (textToFind.equals(text)) {
							foundMatch = true;
							mdlEditorTextArea.setSelectionStart(i);
							mdlEditorTextArea.setSelectionEnd(i + textToFindLength);
							mdlEditorTextArea.requestFocus();
						}
					}
				}
			}
		}
		catch (final Exception exc) {
			exc.printStackTrace();
			ExceptionPopup.display(exc);
		}
	}
}
