// FUN_14004d42c @ 14004d42c

longlong FUN_14004d42c(ushort *param_1,undefined8 *param_2,ulonglong param_3,uint *param_4,
                      longlong param_5)

{
  byte *pbVar1;
  uint uVar2;
  ushort *puVar3;
  longlong lVar4;
  byte *pbVar5;
  ulonglong uVar6;
  uint local_res8 [2];
  
  pbVar5 = (byte *)*param_2;
  lVar4 = 0;
  puVar3 = param_1;
  if (param_1 == (ushort *)0x0) {
    while( true ) {
      if (*pbVar5 == 0) {
        uVar6 = 1;
      }
      else if (pbVar5[1] == 0) {
        uVar6 = 2;
      }
      else {
        uVar6 = (ulonglong)(pbVar5[2] != 0) + 3;
      }
      uVar6 = FUN_1400508ac(0,pbVar5,uVar6,param_4,param_5);
      if (uVar6 == 0xffffffffffffffff) {
        *(undefined1 *)(param_5 + 0x30) = 1;
        *(undefined4 *)(param_5 + 0x2c) = 0x2a;
        return -1;
      }
      if (uVar6 == 0) break;
      if (uVar6 == 4) {
        lVar4 = lVar4 + 1;
      }
      pbVar5 = pbVar5 + uVar6;
      lVar4 = lVar4 + 1;
    }
  }
  else {
    for (; pbVar1 = pbVar5, param_3 != 0; param_3 = param_3 - 1) {
      if (*pbVar5 == 0) {
        uVar6 = 1;
      }
      else if (pbVar5[1] == 0) {
        uVar6 = 2;
      }
      else {
        uVar6 = (ulonglong)(pbVar5[2] != 0) + 3;
      }
      uVar6 = FUN_1400508ac((ulonglong)local_res8,pbVar5,uVar6,param_4,param_5);
      if (uVar6 == 0xffffffffffffffff) {
        *param_2 = pbVar5;
        *(undefined1 *)(param_5 + 0x30) = 1;
        *(undefined4 *)(param_5 + 0x2c) = 0x2a;
        return -1;
      }
      pbVar1 = (byte *)0x0;
      if (uVar6 == 0) {
        *puVar3 = 0;
        break;
      }
      uVar2 = local_res8[0];
      if (0xffff < local_res8[0]) {
        pbVar1 = pbVar5;
        if (param_3 < 2) break;
        local_res8[0] = local_res8[0] - 0x10000;
        param_3 = param_3 - 1;
        *puVar3 = (ushort)(local_res8[0] >> 10) | 0xd800;
        puVar3 = puVar3 + 1;
        uVar2 = (uint)((ushort)local_res8[0] & 0x3ff | 0xdc00);
      }
      *puVar3 = (ushort)uVar2;
      pbVar5 = pbVar5 + uVar6;
      puVar3 = puVar3 + 1;
    }
    *param_2 = pbVar1;
    lVar4 = (longlong)puVar3 - (longlong)param_1 >> 1;
  }
  return lVar4;
}

