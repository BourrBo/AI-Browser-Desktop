// FUN_14002ec94 @ 14002ec94

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

double FUN_14002ec94(double param_1,int *param_2)

{
  byte bVar1;
  ushort uVar2;
  uint uVar3;
  int iVar4;
  ulong *puVar5;
  undefined4 extraout_var_01;
  undefined7 extraout_var;
  undefined6 extraout_var_00;
  uint uVar6;
  double dVar7;
  ushort uStackX_e;
  
  if (param_2 == (int *)0x0) {
    puVar5 = __doserrno();
    *puVar5 = 0x16;
    FUN_14002d030();
    return 0.0;
  }
  uVar3 = _ctrlfp(0x1f80,0xffc0);
  uStackX_e = (ushort)((ulonglong)param_1 >> 0x30);
  if ((uStackX_e & 0x7ff0) == 0x7ff0) {
    *param_2 = -1;
    bVar1 = FUN_14004121c((ulonglong)param_1);
    iVar4 = (int)CONCAT71(extraout_var,bVar1);
    if (((iVar4 != 1) && (iVar4 != 2)) && (iVar4 != 3)) {
      uVar6 = 8;
      dVar7 = param_1 + DAT_14005b9d8;
LAB_14002ed20:
      dVar7 = FUN_140040760(uVar6,0x17,param_1,dVar7,CONCAT44(extraout_var_01,uVar3));
      return dVar7;
    }
  }
  else {
    if ((param_1 == _DAT_14005b9d0) &&
       (uVar2 = FUN_140040704(param_1), (int)CONCAT62(extraout_var_00,uVar2) != 0)) {
      *param_2 = 0;
      uVar6 = 0;
      dVar7 = DAT_14005b9e0;
      goto LAB_14002ed20;
    }
    param_1 = FUN_1400410b4(param_1,param_2);
  }
  _ctrlfp(uVar3,0xffc0);
  return param_1;
}

