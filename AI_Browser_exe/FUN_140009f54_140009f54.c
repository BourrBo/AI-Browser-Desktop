// FUN_140009f54 @ 140009f54

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140009f54(longlong *param_1,LPCSTR param_2)

{
  undefined8 ***pppuVar1;
  undefined1 auStack_58 [40];
  undefined8 **local_30 [2];
  ulonglong local_20;
  ulonglong local_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_58;
  FUN_140024a4c((LPWSTR)local_30,param_2);
  pppuVar1 = local_30;
  if (7 < local_18) {
    pppuVar1 = (undefined8 ***)local_30[0];
  }
  FUN_14000230c(param_1,pppuVar1,local_20);
  FID_conflict__Tidy_deallocate((longlong *)local_30);
  return param_1;
}

