package com.submodule.auth.util;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@Builder
@ToString
public class UserHelper {

    public static UUID fromStringToUUID(String userId){
        return UUID.fromString(userId);
    }
}
