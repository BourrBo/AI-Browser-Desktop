// FUN_140022dd4 @ 140022dd4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *
FUN_140022dd4(undefined8 *param_1,undefined8 param_2,LPCWSTR param_3,undefined8 ***param_4)

{
  undefined8 *****pppppuVar1;
  undefined1 auStack_68 [32];
  char local_48 [8];
  undefined8 *local_40;
  undefined8 ****local_38 [2];
  undefined8 **local_28;
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  local_48[0] = '\0';
  local_40 = param_1;
  FUN_140022e9c(local_38,param_3,local_48);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  if (local_48[0] == '\0') {
    pppppuVar1 = local_38;
    if (7 < local_20) {
      pppppuVar1 = (undefined8 *****)local_38[0];
    }
  }
  else {
    pppppuVar1 = (undefined8 *****)param_4;
    if ((undefined8 **)0x7 < param_4[3]) {
      pppppuVar1 = (undefined8 *****)*param_4;
    }
    local_28 = param_4[2];
  }
  FUN_140001b00(param_1,pppppuVar1,(ulonglong)local_28);
  FID_conflict__Tidy_deallocate((longlong *)local_38);
  return param_1;
}

