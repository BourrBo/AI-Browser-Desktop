// FUN_14004feac @ 14004feac

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_14004feac(byte *param_1,undefined8 *param_2,ulonglong param_3,int *param_4,
                      longlong param_5)

{
  longlong lVar1;
  ulonglong uVar2;
  longlong lVar3;
  longlong lVar5;
  ushort *puVar6;
  ushort *puVar7;
  byte *pbVar8;
  undefined1 auStack_78 [32];
  longlong local_58;
  undefined8 local_50;
  byte local_48 [8];
  ulonglong local_40;
  byte *pbVar4;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStack_78;
  puVar6 = (ushort *)*param_2;
  local_58 = param_5;
  pbVar4 = param_1;
  puVar7 = puVar6;
  local_50 = param_4;
  if (param_1 == (byte *)0x0) {
    lVar5 = 0;
    lVar3 = FUN_1400515a4(local_48,(uint)*puVar6,param_4,param_5);
    lVar1 = local_58;
    while (lVar3 != -1) {
      if ((lVar3 != 0) && (local_48[lVar3 + -1] == 0)) {
        return lVar3 + -1 + lVar5;
      }
      puVar6 = puVar6 + 1;
      lVar5 = lVar5 + lVar3;
      lVar3 = FUN_1400515a4(local_48,(uint)*puVar6,param_4,lVar1);
    }
  }
  else {
    while( true ) {
      pbVar8 = local_48;
      if (3 < param_3) {
        pbVar8 = pbVar4;
      }
      uVar2 = FUN_1400515a4(pbVar8,(uint)*puVar6,local_50,local_58);
      if (uVar2 == 0xffffffffffffffff) {
        *param_2 = puVar7;
        return -1;
      }
      if (pbVar8 != pbVar4) {
        if (param_3 < uVar2) goto LAB_14004ff56;
        FUN_140027850((undefined8 *)pbVar4,(undefined8 *)pbVar8,uVar2);
      }
      if ((uVar2 != 0) && (pbVar4[uVar2 - 1] == 0)) break;
      puVar6 = puVar6 + 1;
      if (uVar2 != 0) {
        puVar7 = puVar6;
      }
      param_3 = param_3 - uVar2;
      pbVar4 = pbVar4 + uVar2;
    }
    puVar7 = (ushort *)0x0;
    pbVar4 = pbVar4 + (uVar2 - 1);
LAB_14004ff56:
    lVar3 = (longlong)pbVar4 - (longlong)param_1;
    *param_2 = puVar7;
  }
  return lVar3;
}

