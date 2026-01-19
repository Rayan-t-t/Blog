package org.blog;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UsuarioTest {
    @Test
    void testCrearUsuario() {
       /* Usuario u = new Usuario("Juan");

        assertEquals("Juan", u.getNombre());
        assertNotNull(u.getPosts());
        assertTrue(u.getPosts().isEmpty());

        */
    }

    @Test
    void testAgregarPostAlUsuario() {
       /* Usuario usuario = new Usuario("Ana");
        Post post = new Post("Título", usuario, "Texto");
        Post post2 = new Post("Título", usuario, "Texto");

        usuario.addPost(post);
        usuario.addPost(post2);
        //u.GetPosts().add(p);

        assertEquals(2, usuario.getPosts().size());
        assertEquals(post, usuario.getPosts().get(0));
        assertEquals(post2, usuario.getPosts().get(1));

        */
    }

    @Test
    void testGetNombreUsuario() {
      /*  Usuario u = new Usuario("Carlos");

        assertEquals("Carlos", u.getNombre());

       */
    }

    @Test
    void testToStringUsuario() {
        /*Usuario u = new Usuario("Carlos");

        assertEquals("Carlos", u.toString());

         */
    }

    @Test
    void testAgregarPostAvanzado()
    {
       /* Usuario usuario = new Usuario("Ana");

        usuario.addPost(null);

        assertEquals(0, usuario.getPosts().size());

        */
    }

    @Test
    void testObtenerPostAvanzado()
    {
       /* Usuario usuario = new Usuario("Ana");
        Post post = new Post("Título", usuario, "Texto");

        usuario.getPosts().add(post);

        assertEquals(0, usuario.getPosts().size());

        */
    }
}
