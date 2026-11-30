package com.hiveworkshop.wc3.gui.modeledit.newstuff.actions.tools;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

import com.hiveworkshop.wc3.gui.modeledit.actions.newsys.ModelStructureChangeListener;
import com.hiveworkshop.wc3.mdl.AnimFlag;
import com.hiveworkshop.wc3.mdl.EditableModel;
import com.hiveworkshop.wc3.mdl.Geoset;
import com.hiveworkshop.wc3.mdl.GeosetAnim;
import com.hiveworkshop.wc3.mdl.v2.timelines.InterpolationType;

public class CopyGeosetVisibilityActionTest {
	@Test
	public void copiesVisibilityWithoutSharingTimelineState() {
		final EditableModel model = new EditableModel("TestModel");
		final Geoset source = addGeoset(model);
		final Geoset firstTarget = addGeoset(model);
		final Geoset secondTarget = addGeoset(model);
		final AnimFlag sourceVisibility = visibility(100, 1.0, 200, 0.0);
		source.forceGetGeosetAnim().setVisibilityFlag(sourceVisibility);

		final CopyGeosetVisibilityAction action = new CopyGeosetVisibilityAction(model, source,
				Arrays.asList(firstTarget, secondTarget), ModelStructureChangeListener.DO_NOTHING);
		action.redo();

		assertEquals(sourceVisibility.getTimes(), firstTarget.getVisibilityFlag().getTimes());
		assertEquals(sourceVisibility.getValues(), firstTarget.getVisibilityFlag().getValues());
		assertNotSame(sourceVisibility, firstTarget.getVisibilityFlag());
		assertNotSame(firstTarget.getVisibilityFlag(), secondTarget.getVisibilityFlag());
		firstTarget.getVisibilityFlag().setInterpType(InterpolationType.DONT_INTERP);
		assertEquals(InterpolationType.LINEAR, sourceVisibility.getInterpTypeAsEnum());
	}

	@Test
	public void restoresExistingVisibilityOnUndoAndRedo() {
		final EditableModel model = new EditableModel("TestModel");
		final Geoset source = addGeoset(model);
		final Geoset target = addGeoset(model);
		final AnimFlag sourceVisibility = visibility(100, 1.0, 200, 0.0);
		final AnimFlag oldVisibility = visibility(10, 0.5, 20, 0.75);
		source.forceGetGeosetAnim().setVisibilityFlag(sourceVisibility);
		target.forceGetGeosetAnim().setVisibilityFlag(oldVisibility);

		final CopyGeosetVisibilityAction action = new CopyGeosetVisibilityAction(model, source,
				Collections.singletonList(target), ModelStructureChangeListener.DO_NOTHING);
		action.redo();
		assertEquals(sourceVisibility.getTimes(), target.getVisibilityFlag().getTimes());

		action.undo();
		assertSame(oldVisibility, target.getVisibilityFlag());

		action.redo();
		assertEquals(sourceVisibility.getTimes(), target.getVisibilityFlag().getTimes());
	}

	@Test
	public void removesNewGeosetAnimOnUndoAndCanRedoIt() {
		final EditableModel model = new EditableModel("TestModel");
		final Geoset source = addGeoset(model);
		final Geoset target = addGeoset(model);
		source.forceGetGeosetAnim().setVisibilityFlag(visibility(100, 1.0, 200, 0.0));
		assertNull(target.getGeosetAnim());

		final CopyGeosetVisibilityAction action = new CopyGeosetVisibilityAction(model, source,
				Collections.singletonList(target), ModelStructureChangeListener.DO_NOTHING);
		action.redo();
		final GeosetAnim createdAnim = target.getGeosetAnim();
		assertNotNull(createdAnim);
		assertTrue(model.contains(createdAnim));

		action.undo();
		assertNull(target.getGeosetAnim());
		assertFalse(model.contains(createdAnim));

		action.redo();
		assertSame(createdAnim, target.getGeosetAnim());
		assertTrue(model.contains(createdAnim));
	}

	private static Geoset addGeoset(final EditableModel model) {
		final Geoset geoset = new Geoset();
		model.add(geoset);
		return geoset;
	}

	private static AnimFlag visibility(final int firstTime, final double firstValue, final int secondTime,
			final double secondValue) {
		final AnimFlag visibility = new AnimFlag("Alpha");
		visibility.setInterpType(InterpolationType.LINEAR);
		visibility.addEntry(firstTime, firstValue);
		visibility.addEntry(secondTime, secondValue);
		return visibility;
	}
}
