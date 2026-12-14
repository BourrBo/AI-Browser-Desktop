// FUN_14000f4b8 @ 14000f4b8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong *
FUN_14000f4b8(undefined8 param_1,longlong *param_2,longlong *param_3,longlong *param_4,
             longlong param_5,uint *param_6,ulonglong *param_7)

{
  longlong lVar1;
  byte bVar2;
  char cVar3;
  undefined7 extraout_var;
  undefined8 *puVar4;
  ulonglong uVar5;
  undefined1 auStackY_b8 [32];
  int local_88 [2];
  byte *local_80;
  longlong *local_78;
  byte local_70 [32];
  ulonglong local_50;
  
  local_50 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  local_78 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  (**(code **)(*local_78 + 8))();
  bVar2 = FUN_14000d294(param_1,(char *)local_70,param_3,param_4,*(uint *)(param_5 + 0x18),
                        (longlong)&local_80);
  if (local_78 != (longlong *)0x0) {
    puVar4 = (undefined8 *)(**(code **)(*local_78 + 0x10))();
    if (puVar4 != (undefined8 *)0x0) {
      (**(code **)*puVar4)(puVar4,1);
    }
  }
  if (local_70[0] == 0) {
    *param_6 = 2;
    *param_7 = 0;
  }
  else {
    uVar5 = FUN_140025f7c(local_70,(longlong *)&local_80,(uint)CONCAT71(extraout_var,bVar2),local_88
                         );
    *param_7 = uVar5;
    if ((local_80 == local_70) || (local_88[0] != 0)) {
      *param_6 = 2;
    }
  }
  cVar3 = FUN_1400106e0(param_3,param_4);
  if (cVar3 != '\0') {
    *param_6 = *param_6 | 1;
  }
  lVar1 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = lVar1;
  return param_2;
}

