// FUN_14002ed8c @ 14002ed8c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

double FUN_14002ed8c(double param_1,int param_2)

{
  byte bVar1;
  uint uVar2;
  int iVar3;
  undefined4 extraout_var_00;
  undefined7 extraout_var;
  uint uVar4;
  short sVar5;
  double dVar6;
  ushort uStackX_e;
  int local_res18 [2];
  
  uVar2 = _ctrlfp(0x1f80,0xffc0);
  uStackX_e = (ushort)((ulonglong)param_1 >> 0x30);
  if ((uStackX_e & 0x7ff0) == 0x7ff0) {
    bVar1 = FUN_14004121c((ulonglong)param_1);
    iVar3 = (int)CONCAT71(extraout_var,bVar1);
    if ((iVar3 != 1) && (iVar3 != 2)) {
      if (iVar3 == 3) {
        param_1 = FUN_140040c50(param_1,(double)param_2);
        goto LAB_14002ee0c;
      }
      dVar6 = param_1 + DAT_14005b9d8;
      uVar4 = 8;
      goto LAB_14002eec3;
    }
    goto LAB_14002ee0c;
  }
  if (param_1 == _DAT_14005b9d0) goto LAB_14002ee0c;
  dVar6 = FUN_1400410b4(param_1,local_res18);
  if (param_2 < 0) {
    if (local_res18[0] < -0x80000000 - param_2) {
LAB_14002ee80:
      dVar6 = dVar6 * _DAT_14005b9d0;
LAB_14002ee88:
      uVar4 = 0x12;
      goto LAB_14002eec3;
    }
LAB_14002ee58:
    local_res18[0] = local_res18[0] + param_2;
    if (0xa00 < local_res18[0]) goto LAB_14002eeae;
    sVar5 = (short)local_res18[0];
    if (local_res18[0] < 0x401) {
      if (local_res18[0] < -0x9fd) goto LAB_14002ee80;
      if (-0x3fe < local_res18[0]) {
        param_1 = (double)_set_exp(dVar6,sVar5);
LAB_14002ee0c:
        _ctrlfp(uVar2,0xffc0);
        return param_1;
      }
      dVar6 = (double)_set_exp(dVar6,sVar5 + 0x600);
      goto LAB_14002ee88;
    }
    dVar6 = (double)_set_exp(dVar6,sVar5 + -0x600);
  }
  else {
    if (local_res18[0] <= 0x7fffffff - param_2) goto LAB_14002ee58;
LAB_14002eeae:
    dVar6 = (double)FUN_140041364(DAT_14005fbf8,(ulonglong)dVar6);
  }
  uVar4 = 0x11;
LAB_14002eec3:
  dVar6 = FUN_140040854(uVar4,0x19,param_1,(double)param_2,dVar6,CONCAT44(extraout_var_00,uVar2));
  return dVar6;
}

