// FUN_14000ed4c @ 14000ed4c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong *
FUN_14000ed4c(undefined8 param_1,longlong *param_2,longlong *param_3,longlong *param_4,
             longlong param_5,uint *param_6,short *param_7)

{
  longlong lVar1;
  byte bVar2;
  char cVar3;
  uint uVar4;
  undefined7 extraout_var;
  undefined8 *puVar5;
  byte *pbVar6;
  undefined1 auStackY_b8 [32];
  uint local_88 [2];
  byte *local_80;
  longlong *local_78;
  byte local_70;
  byte local_6f [31];
  ulonglong local_50;
  
  local_50 = DAT_140071348 ^ (ulonglong)auStackY_b8;
  local_78 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
  (**(code **)(*local_78 + 8))();
  bVar2 = FUN_14000d294(param_1,(char *)&local_70,param_3,param_4,*(uint *)(param_5 + 0x18),
                        (longlong)&local_80);
  local_88[0] = (uint)CONCAT71(extraout_var,bVar2);
  if ((local_78 != (longlong *)0x0) &&
     (puVar5 = (undefined8 *)(**(code **)(*local_78 + 0x10))(), puVar5 != (undefined8 *)0x0)) {
    (**(code **)*puVar5)(puVar5,1);
  }
  if (local_70 == 0) {
    *param_6 = 2;
    *param_7 = 0;
  }
  else {
    pbVar6 = local_6f;
    if (local_70 != 0x2d) {
      pbVar6 = &local_70;
    }
    uVar4 = _Stoulx(pbVar6,&local_80,local_88[0],local_88);
    *param_7 = (short)uVar4;
    if (((local_80 == pbVar6) || (local_88[0] != 0)) || (0xffff < uVar4)) {
      *param_6 = 2;
      *param_7 = -1;
    }
    else if (local_70 == 0x2d) {
      *param_7 = -(short)uVar4;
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

