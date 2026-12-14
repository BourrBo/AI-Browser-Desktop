// _Stolx @ 140025cac

/* Library Function - Single Match
    _Stolx
   
   Library: Visual Studio 2019 Release */

uint _Stolx(byte *param_1,longlong *param_2,uint param_3,undefined4 *param_4)

{
  int iVar1;
  uint uVar2;
  ulong *puVar3;
  byte bVar4;
  byte *pbVar5;
  longlong *plVar6;
  longlong local_28 [2];
  
  bVar4 = *param_1;
  pbVar5 = param_1;
  plVar6 = local_28;
  if (param_2 != (longlong *)0x0) {
    plVar6 = param_2;
  }
  while (iVar1 = isspace((uint)bVar4), iVar1 != 0) {
    bVar4 = pbVar5[1];
    pbVar5 = pbVar5 + 1;
  }
  bVar4 = *pbVar5;
  if ((bVar4 - 0x2b & 0xfd) == 0) {
    pbVar5 = pbVar5 + 1;
  }
  else {
    bVar4 = 0x2b;
  }
  uVar2 = _Stoulx(pbVar5,plVar6,param_3,param_4);
  if (pbVar5 == (byte *)*plVar6) {
    *plVar6 = (longlong)param_1;
LAB_140025d26:
    if (uVar2 != 0) goto LAB_140025d40;
  }
  else if (param_1 == (byte *)*plVar6) goto LAB_140025d26;
  if (((bVar4 != 0x2b) || (uVar2 < 0x80000000)) && ((bVar4 != 0x2d || (uVar2 < 0x80000001)))) {
    if (bVar4 != 0x2d) {
      return uVar2;
    }
    return -uVar2;
  }
LAB_140025d40:
  puVar3 = __doserrno();
  *puVar3 = 0x22;
  if (param_4 != (undefined4 *)0x0) {
    *param_4 = 1;
  }
  uVar2 = 0x7fffffff;
  if (bVar4 == 0x2d) {
    uVar2 = 0x80000000;
  }
  return uVar2;
}

