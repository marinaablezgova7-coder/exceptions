import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WallServiceTest {

    @BeforeEach
    fun clearBeforeTest() {
        WallService.clear()
    }

    @Test
    fun add() {
        val post = Post(
            id = 0,
            ownerId = 1,
            fromId = 1,
            createdBy = null,
            date = 1,
            text = "Тестовый пост",
            replyOwnerId = null,
            replyPostId = null,
            friendsOnly = false,
            copyright = null,
            signerId = null,
            canPin = true,
            canDelete = true,
            canEdit = true,
            isPinned = false,
            markedAsAds = false,
            isFavorite = false
        )

        val result = WallService.add(post)

        assertTrue(result.id != 0)
    }

    @Test
    fun updateExisting() {

        val post1 = WallService.add(
            Post(
                id = 0,
                ownerId = 1,
                fromId = 1,
                createdBy = null,
                date = 1,
                text = "Первый",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        WallService.add(
            Post(
                id = 0,
                ownerId = 2,
                fromId = 2,
                createdBy = null,
                date = 2,
                text = "Второй",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        val update = Post(
            id = post1.id,
            ownerId = 10,
            fromId = 10,
            createdBy = null,
            date = 100,
            text = "Обновленный пост",
            replyOwnerId = null,
            replyPostId = null,
            friendsOnly = false,
            copyright = null,
            signerId = null,
            canPin = true,
            canDelete = true,
            canEdit = true,
            isPinned = false,
            markedAsAds = false,
            isFavorite = false
        )

        val result = WallService.update(update)

        assertTrue(result)
    }

    @Test
    fun updateNotExisting() {

        WallService.add(
            Post(
                id = 0,
                ownerId = 1,
                fromId = 1,
                createdBy = null,
                date = 1,
                text = "Первый",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        val update = Post(
            id = 999,
            ownerId = 10,
            fromId = 10,
            createdBy = null,
            date = 100,
            text = "Не существует",
            replyOwnerId = null,
            replyPostId = null,
            friendsOnly = false,
            copyright = null,
            signerId = null,
            canPin = true,
            canDelete = true,
            canEdit = true,
            isPinned = false,
            markedAsAds = false,
            isFavorite = false
        )

        val result = WallService.update(update)

        assertFalse(result)
    }

    @Test
    fun shouldCreateComment() {

        val post = WallService.add(
            Post(
                id = 0,
                ownerId = 1,
                fromId = 1,
                createdBy = null,
                date = 1,
                text = "Пост",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        val comment = Comment(
            id = 1,
            fromId = 2,
            date = 100,
            text = "Комментарий"
        )

        val result = WallService.createComment(post.id, comment)

        assertEquals(comment, result)
    }

    @Test
    fun shouldThrowPostNotFoundException() {

        val comment = Comment(
            id = 1,
            fromId = 2,
            date = 100,
            text = "Комментарий"
        )

        assertThrows<PostNotFoundException> {
            WallService.createComment(999, comment)
        }
    }

    @Test
    fun shouldReportComment() {

        val post = WallService.add(
            Post(
                id = 0,
                ownerId = 1,
                fromId = 1,
                createdBy = null,
                date = 1,
                text = "Пост",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        val comment = Comment(
            id = 1,
            fromId = 2,
            date = 100,
            text = "Комментарий"
        )

        WallService.createComment(post.id, comment)

        assertTrue(
            WallService.reportComment(
                ownerId = 1,
                commentId = 1,
                reason = 0
            )
        )
    }

    @Test
    fun shouldThrowWrongCommentId() {

        assertThrows<PostNotFoundException> {
            WallService.reportComment(
                ownerId = 1,
                commentId = 999,
                reason = 0
            )
        }
    }

    @Test
    fun shouldThrowWrongReason() {

        val post = WallService.add(
            Post(
                id = 0,
                ownerId = 1,
                fromId = 1,
                createdBy = null,
                date = 1,
                text = "Пост",
                replyOwnerId = null,
                replyPostId = null,
                friendsOnly = false,
                copyright = null,
                signerId = null,
                canPin = true,
                canDelete = true,
                canEdit = true,
                isPinned = false,
                markedAsAds = false,
                isFavorite = false
            )
        )

        val comment = Comment(
            id = 1,
            fromId = 2,
            date = 100,
            text = "Комментарий"
        )

        WallService.createComment(post.id, comment)

        assertThrows<IllegalArgumentException> {
            WallService.reportComment(
                ownerId = 1,
                commentId = 1,
                reason = 20
            )
        }
    }
}

