// FUN_14000e9a4 @ 14000e9a4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14000e9a4(undefined8 *param_1,undefined8 *param_2)

{
  undefined1 auStack_58 [32];
  undefined8 local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  FUN_140027850(local_38,param_1,0x20);
  FUN_140027850(param_1,param_2,0x20);
  FUN_140027850(param_2,local_38,0x20);
  return;
}

