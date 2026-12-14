// FUN_140009a14 @ 140009a14

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140009a14(longlong *param_1,LPCSTR param_2)

{
  undefined8 ***pppuVar1;
  undefined1 auStack_68 [40];
  longlong *local_40;
  undefined8 **local_38 [2];
  ulonglong local_28;
  ulonglong local_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  local_40 = param_1;
  FUN_140002e14(param_1,1);
  FUN_140024a4c((LPWSTR)local_38,param_2);
  pppuVar1 = local_38;
  if (7 < local_20) {
    pppuVar1 = (undefined8 ***)local_38[0];
  }
  FUN_14000230c(param_1,pppuVar1,local_28);
  FID_conflict__Tidy_deallocate((longlong *)local_38);
  return param_1;
}

