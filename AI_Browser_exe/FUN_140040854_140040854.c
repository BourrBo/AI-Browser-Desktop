// FUN_140040854 @ 140040854

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

double FUN_140040854(uint param_1,uint param_2,undefined8 param_3,undefined8 param_4,double param_5,
                    ulonglong param_6)

{
  bool bVar1;
  int iVar2;
  undefined7 extraout_var;
  undefined8 uVar3;
  ulonglong uVar4;
  undefined1 auStackY_108 [32];
  undefined8 local_c8 [2];
  uint local_b8 [12];
  undefined8 local_88;
  uint local_78;
  ulonglong local_48;
  
  uVar4 = param_6;
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_108;
  local_c8[0] = param_3;
  bVar1 = FUN_14004095c(param_1,&param_5,param_6);
  if ((int)CONCAT71(extraout_var,bVar1) == 0) {
    local_78 = local_78 & 0xffffffe3 | 3;
    local_88 = param_4;
    FUN_140040c80(local_b8,&param_6,(ulonglong)param_1,param_2,(uint *)local_c8,(uint *)&param_5,0);
    uVar4 = param_6;
  }
  iVar2 = _errcode(param_1);
  uVar3 = FUN_14003d760();
  if (((char)uVar3 == '\0') || (iVar2 == 0)) {
    FUN_140040fb4(iVar2);
    _ctrlfp((uint)uVar4,0xffc0);
  }
  else {
    param_5 = (double)FUN_140040fe4(iVar2,param_2,param_3,param_4,param_5,(uint)uVar4);
  }
  return param_5;
}

