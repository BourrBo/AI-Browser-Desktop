// FUN_14004cc10 @ 14004cc10

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8
FUN_14004cc10(undefined8 param_1,uint param_2,undefined8 param_3,int param_4,uint param_5,
             uint param_6,undefined8 param_7,undefined8 param_8,int param_9)

{
  undefined8 uVar1;
  bool bVar2;
  uint uVar3;
  undefined4 extraout_var_00;
  undefined7 extraout_var;
  undefined8 uVar4;
  undefined1 auStackY_108 [32];
  undefined8 local_c8;
  ulonglong local_c0;
  uint local_b8 [12];
  undefined8 local_88;
  uint local_78;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_108;
  uVar3 = _ctrlfp(0x1f80,0xffc0);
  local_c0 = CONCAT44(extraout_var_00,uVar3);
  local_c8 = param_3;
  bVar2 = _exception_enabled(param_5,local_c0);
  uVar1 = param_8;
  if ((int)CONCAT71(extraout_var,bVar2) == 0) {
    if (param_9 == 2) {
      local_88 = param_8;
      local_78 = local_78 & 0xffffffe3 | 3;
    }
    FUN_140040c58(local_b8,&local_c0,(ulonglong)param_5,param_2,(uint *)&param_7,(uint *)&local_c8);
  }
  uVar4 = FUN_14003d760();
  if (((char)uVar4 == '\0') || (param_4 == 0)) {
    FUN_140040fb4(param_4);
    _ctrlfp((uint)local_c0,0xffc0);
  }
  else {
    local_c8 = FUN_14004caec(param_4,(ulonglong)param_6,param_1,param_7,uVar1,local_c8,
                             (uint)local_c0);
  }
  return local_c8;
}

