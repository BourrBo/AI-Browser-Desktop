// FUN_14001d9ac @ 14001d9ac

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_14001d9ac(undefined8 *param_1)

{
  ushort *puVar1;
  undefined1 auStack_68 [32];
  undefined8 *local_48;
  longlong local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  local_48 = param_1;
  puVar1 = (ushort *)FUN_140022db0(local_38);
  FUN_140018ac4(param_1,puVar1);
  FID_conflict__Tidy_deallocate(local_38);
  return param_1;
}

