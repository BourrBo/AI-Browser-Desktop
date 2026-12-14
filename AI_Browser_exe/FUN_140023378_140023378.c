// FUN_140023378 @ 140023378

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_140023378(undefined8 *param_1)

{
  short *psVar1;
  undefined1 auStack_68 [40];
  undefined8 *local_40;
  longlong local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  local_40 = param_1;
  psVar1 = (short *)FUN_1400231b0(local_38,(HMODULE)0x0);
  FUN_14001f428(param_1,psVar1);
  FID_conflict__Tidy_deallocate(local_38);
  return param_1;
}

