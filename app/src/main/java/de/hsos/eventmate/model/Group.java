package de.hsos.eventmate.model;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.ArrayList;
import java.util.List;

@Entity(tableName = "groups")
public class Group {

    @PrimaryKey(autoGenerate = true)
    int groupId;
    String groupName;

    List<Integer> memberIds; // Assuming member IDs are integers, adjust as necessary
    String colorCode; // Hex color code for the grou                p

    public Group(int groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.memberIds = null; // Initialize with null or an empty list if preferred
        this.colorCode = "#FFFFFF"; // Default color code, can be changed later
    }

    public int getGroupId() {
        return groupId;
    }
    public String getGroupName() {
        return groupName;
    }

    public List<Integer> getMemberIds() {
        return memberIds;
    }

    public String getColorCode() {
        return colorCode;
    }
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
    public void setMemberIds(List<Integer> memberIds) {
        this.memberIds = memberIds;
    }
    public void setColorCode(String colorCode) {
        this.colorCode = colorCode;
    }
    void addMemberId(Integer memberId) {
        if (this.memberIds == null) {
            this.memberIds = new ArrayList<>();
        }
        this.memberIds.add(memberId);
    }
    void removeMemberId(Integer memberId) {
        if (this.memberIds != null) {
            this.memberIds.remove(memberId);
        }
    }
    void updateGroupName(String newGroupName) {
        this.groupName = newGroupName;
    }
    void updateColorCode(String newColorCode) {
        this.colorCode = newColorCode;
    }
}
