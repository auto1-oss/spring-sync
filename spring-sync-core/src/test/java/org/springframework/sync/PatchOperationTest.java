package org.springframework.sync;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

public class PatchOperationTest {

    @Test
    public void shouldBeEqual() {
        assertEquals(new ReplaceOperation("/path1", 2), new ReplaceOperation("/path1", 2));
        assertEquals(new RemoveOperation("/path2"), new RemoveOperation("/path2"));
        assertEquals(new MoveOperation("/path1", "/path2"), new MoveOperation("/path1", "/path2"));
        assertEquals(new AddOperation("/path3", 2), new AddOperation("/path3", 2));
        assertEquals(new CopyOperation("/path3", "path1"), new CopyOperation("/path3", "path1"));
        assertEquals(new TestOperation("/path3", 1), new TestOperation("/path3", 1));
    }

    @Test
    public void shouldNotBeEqual() {
        assertNotEquals(new ReplaceOperation("/path1", 3), new ReplaceOperation("/path1", 2));
        assertNotEquals(new ReplaceOperation("/path3", 2), new ReplaceOperation("/path1", 2));
        assertNotEquals(new RemoveOperation("/path1"), new RemoveOperation("/path2"));
        assertNotEquals(new MoveOperation("/path1", "/path2"), new MoveOperation("/path1", "/path3"));
        assertNotEquals(new MoveOperation("/path2", "/path1"), new MoveOperation("/path3", "/path1"));
        assertNotEquals(new AddOperation("/path3", 2), new AddOperation("/path3", 4));
        assertNotEquals(new AddOperation("/path3", 2), new MoveOperation("/path3", "path1"));
        assertNotEquals(new CopyOperation("/path3", "path1"), new MoveOperation("/path3", "path1"));
        assertNotEquals(new CopyOperation("/path3", "path1"), new CopyOperation("/path3", "path2"));
        assertNotEquals(new TestOperation("/path1", 1), new TestOperation("/path3", 1));
    }

    @Test
    public void shouldCreateProperToString() {
        assertEquals("ReplaceOperation{op='replace', path='/path1', value='3'}", new ReplaceOperation("/path1", 3).toString());
        assertEquals("RemoveOperation{op='remove', path='/path2', value='null'}", new RemoveOperation("/path2").toString());
        assertEquals("AddOperation{op='add', path='/path3', value='simple add'}", new AddOperation("/path3", "simple add").toString());
        assertEquals("TestOperation{op='test', path='/path2', value='some test'}", new TestOperation("/path2", "some test").toString());
        assertEquals("MoveOperation{op='move', from='/path2', to='/path1'}", new MoveOperation("/path1", "/path2").toString());
        assertEquals("CopyOperation{op='copy', from='/path3', to='/path1'}", new CopyOperation("/path1", "/path3").toString());
    }
}
