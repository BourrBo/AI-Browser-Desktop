// FUN_140040760 @ 140040760

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

double FUN_140040760(uint param_1,uint param_2,undefined8 param_3,double param_4,ulonglong param_5)

{
  bool bVar1;
  int iVar2;
  undefined7 extraout_var;
  undefined8 uVar3;
  ulonglong uVar4;
  undefined1 auStackY_f8 [32];
  double local_b8;
  undefined8 local_b0;
  uint local_a8 [16];
  uint local_68;
  ulonglong local_38;
  
  uVar4 = param_5;
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_f8;
  local_b8 = param_4;
  local_b0 = param_3;
  bVar1 = FUN_14004095c(param_1,&local_b8,param_5);
  if ((int)CONCAT71(extraout_var,bVar1) == 0) {
    local_68 = local_68 & 0xfffffffe;
    FUN_140040c80(local_a8,&param_5,(ulonglong)param_1,param_2,(uint *)&local_b0,(uint *)&local_b8,0
                 );
    uVar4 = param_5;
  }
  iVar2 = _errcode(param_1);
  uVar3 = FUN_14003d760();
  if (((char)uVar3 == '\0') || (iVar2 == 0)) {
    FUN_140040fb4(iVar2);
    _ctrlfp((uint)uVar4,0xffc0);
  }
  else {
    local_b8 = (double)FUN_140040fe4(iVar2,param_2,param_3,0,local_b8,(uint)uVar4);
  }
  return local_b8;
}

