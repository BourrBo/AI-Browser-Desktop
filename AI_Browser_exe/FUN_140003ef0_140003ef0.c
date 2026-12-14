// FUN_140003ef0 @ 140003ef0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_140003ef0(longlong *param_1,short *param_2)

{
  longlong *plVar1;
  undefined1 auStack_58 [32];
  longlong local_38 [4];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  plVar1 = FUN_140018b94(local_38,(short *)param_1,param_2);
  if (param_1 != plVar1) {
    FID_conflict__Tidy_deallocate(param_1);
    FUN_140027850(param_1,plVar1,0x20);
    plVar1[3] = 7;
    plVar1[2] = 0;
    *(undefined2 *)plVar1 = 0;
  }
  FID_conflict__Tidy_deallocate(local_38);
  return param_1;
}

