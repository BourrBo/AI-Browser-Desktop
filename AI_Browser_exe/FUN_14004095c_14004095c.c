// FUN_14004095c @ 14004095c

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

bool FUN_14004095c(uint param_1,double *param_2,ulonglong param_3)

{
  double dVar1;
  double dVar2;
  bool bVar3;
  int iVar4;
  ulonglong uVar5;
  uint uVar6;
  char cVar7;
  bool bVar8;
  double dVar9;
  uint uVar10;
  uint uVar11;
  char local_res8;
  int local_68 [2];
  undefined8 local_60;
  
  uVar6 = param_1 & 0x1f;
  if (((param_1 & 8) != 0) && ((char)param_3 < '\0')) {
    _set_statfp(1);
    uVar6 = param_1 & 0x17;
    goto LAB_140040c0d;
  }
  if (((param_1 & 4) != 0) && ((param_3 >> 9 & 1) != 0)) {
    _set_statfp(4);
    uVar6 = param_1 & 0x1b;
    goto LAB_140040c0d;
  }
  if (((param_1 & 1) == 0) || ((param_3 >> 10 & 1) == 0)) {
    if (((param_1 & 2) == 0) || ((param_3 >> 0xb & 1) == 0)) goto LAB_140040c0d;
    uVar6 = param_1 >> 4 & 1;
    if (*param_2 == 0.0) {
LAB_140040c02:
      _set_statfp(0x10);
    }
    else {
      dVar9 = FUN_1400410b4(*param_2,local_68);
      local_68[0] = local_68[0] + -0x600;
      if (local_68[0] < -0x432) {
        uVar6 = 1;
        dVar2 = dVar9 * 0.0;
        local_60 = dVar9;
      }
      else {
        cVar7 = '\0';
        bVar3 = false;
        local_res8 = '\0';
        local_60 = (double)((ulonglong)dVar9 & 0xfffffffffffff | 0x10000000000000);
        dVar2 = local_60;
        if (local_68[0] < -0x3fd) {
          local_60._0_4_ = (uint)((ulonglong)dVar9 & 0xfffffffffffff);
          uVar5 = (ulonglong)(-local_68[0] - 0x3fd);
          local_60._4_4_ = SUB84(dVar2,4);
          bVar3 = false;
          do {
            if ((((uint)local_60 & 1) != 0) && (uVar6 == 0)) {
              uVar6 = 1;
            }
            bVar8 = cVar7 != '\0';
            cVar7 = (char)((uint)local_60 & 1);
            if (bVar8) {
              bVar3 = true;
            }
            local_60._0_4_ = (uint)local_60 >> 1;
            if ((local_60._4_4_ & 1) != 0) {
              local_60._0_4_ = (uint)local_60 | 0x80000000;
            }
            local_60._4_4_ = local_60._4_4_ >> 1;
            uVar5 = uVar5 - 1;
          } while (uVar5 != 0);
          local_res8 = cVar7;
        }
        uVar10 = SUB84(local_60,0);
        uVar11 = (uint)((ulonglong)local_60 >> 0x20);
        if (dVar9 < 0.0) {
          uVar10 = uVar10 ^ _DAT_140059550;
          uVar11 = uVar11 ^ _UNK_140059554;
          local_60 = (double)CONCAT44(uVar11,uVar10);
        }
        bVar8 = dVar9 < 0.0;
        if ((local_res8 != '\0') || (dVar2 = (double)CONCAT44(uVar11,uVar10), bVar3)) {
          iVar4 = fegetround();
          if (iVar4 == 0) {
            dVar2 = (double)CONCAT44(uVar11,uVar10);
            if (local_res8 != '\0') {
              if (!bVar3) {
                bVar8 = (bool)((byte)local_60 & 1);
                goto LAB_140040be5;
              }
              goto LAB_140040be7;
            }
          }
          else {
            if (iVar4 != 0x100) {
              dVar2 = (double)CONCAT44(uVar11,uVar10);
              if (iVar4 != 0x200) goto LAB_140040bf8;
              bVar8 = 0.0 <= dVar9;
            }
LAB_140040be5:
            dVar2 = (double)CONCAT44(uVar11,uVar10);
            if (bVar8 != false) {
LAB_140040be7:
              local_60 = (double)((longlong)local_60 + 1);
              dVar2 = local_60;
            }
          }
        }
      }
LAB_140040bf8:
      *param_2 = dVar2;
      if (uVar6 != 0) goto LAB_140040c02;
    }
    uVar6 = param_1 & 0x1d;
    goto LAB_140040c0d;
  }
  _set_statfp(8);
  uVar5 = param_3 & 0x6000;
  dVar9 = DAT_14005fbf8;
  dVar2 = DAT_14005fbf8;
  if (uVar5 == 0) {
    dVar1 = *param_2;
joined_r0x000140040a2f:
    if (dVar1 <= _DAT_14005b9d0) {
      dVar9 = (double)CONCAT44((uint)((ulonglong)dVar2 >> 0x20) ^ _UNK_140059554,
                               SUB84(dVar2,0) ^ _DAT_140059550);
    }
    *param_2 = dVar9;
  }
  else {
    if (uVar5 == 0x2000) {
      dVar1 = *param_2;
      dVar9 = DAT_14005fc00;
      goto joined_r0x000140040a2f;
    }
    dVar2 = DAT_14005fc00;
    if (uVar5 == 0x4000) {
      dVar1 = *param_2;
      goto joined_r0x000140040a2f;
    }
    if (uVar5 == 0x6000) {
      dVar1 = *param_2;
      dVar9 = DAT_14005fc00;
      goto joined_r0x000140040a2f;
    }
  }
  uVar6 = param_1 & 0x1e;
LAB_140040c0d:
  if (((param_1 & 0x10) != 0) && ((param_3 >> 0xc & 1) != 0)) {
    _set_statfp(0x20);
    uVar6 = uVar6 & 0xffffffef;
  }
  return uVar6 == 0;
}

