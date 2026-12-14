// FUN_14001ead4 @ 14001ead4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_14001ead4(longlong *param_1,DWORD param_2,LPCVOID param_3)

{
  longlong *plVar1;
  longlong *plVar2;
  undefined1 auStack_178 [32];
  undefined4 local_158;
  longlong *local_150;
  longlong local_148;
  undefined1 local_140 [128];
  undefined **local_c0 [13];
  undefined8 *local_58;
  ulonglong local_50;
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_178;
  local_158 = 0;
  local_150 = param_1;
  FUN_140002e14(&local_148,1);
  plVar1 = FUN_14001ec10((longlong *)&local_58,param_2,param_3);
  FUN_1400012f0(&local_148,"system error ");
  FUN_1400176c4(&local_148,param_2);
  FUN_1400012f0(&local_148," (");
  plVar2 = plVar1;
  if (7 < (ulonglong)plVar1[3]) {
    plVar2 = (longlong *)*plVar1;
  }
  FUN_14000230c(&local_148,plVar2,plVar1[2]);
  FUN_1400012f0(&local_148,")");
  FID_conflict__Tidy_deallocate((longlong *)&local_58);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 7;
  *(undefined2 *)param_1 = 0;
  local_158 = 8;
  FUN_1400045c0((longlong)local_140,(longlong *)&local_58);
  if (local_58 != (undefined8 *)0x0) {
    FID_conflict_assign(param_1,local_58,local_50);
  }
  FUN_140003a14((longlong)local_c0);
  local_c0[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_c0);
  return param_1;
}

