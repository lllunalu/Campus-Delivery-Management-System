package com.express.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.w3c.dom.Text;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author zhaoxs875
 * @since 2022-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class Problem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 问题标题
     */
    private String title;

    /**
     * 问题内容
     */
    private String content;

    /**
     * 问题照片
     */
    private String img;

    /**
     * 提问人
     */
    private String askPeople;

    /**
     * 提问人
     */
    private String askId;

    /**
     * 提问时间
     */
    private String askTime;
    /**
     * 回复内容
     */
    private String answerContent;
    /**
     * 回复人
     */
    private String answerPeople;
    /**
     * 回复人id
     */
    private String answerId;
    /**
     * 回复时间
     */
    private String answerTime;
    /**
     * 状态
     */
    private String status;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getAskPeople() {
        return askPeople;
    }

    public void setAskPeople(String askPeople) {
        this.askPeople = askPeople;
    }

    public String getAskId() {
        return askId;
    }

    public void setAskId(String askId) {
        this.askId = askId;
    }

    public String getAskTime() {
        return askTime;
    }

    public void setAskTime(String askTime) {
        this.askTime = askTime;
    }

    public String getAnswerContent() {
        return answerContent;
    }

    public void setAnswerContent(String answerContent) {
        this.answerContent = answerContent;
    }

    public String getAnswerPeople() {
        return answerPeople;
    }

    public void setAnswerPeople(String answerPeople) {
        this.answerPeople = answerPeople;
    }

    public String getAnswerId() {
        return answerId;
    }

    public void setAnswerId(String answerId) {
        this.answerId = answerId;
    }

    public String getAnswerTime() {
        return answerTime;
    }

    public void setAnswerTime(String answerTime) {
        this.answerTime = answerTime;
    }
}
