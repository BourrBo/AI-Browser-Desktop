// FUN_140050db0 @ 140050db0

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

double FUN_140050db0(void)

{
  undefined1 auVar1 [16];
  undefined1 auVar2 [16];
  undefined1 auVar3 [16];
  undefined1 auVar4 [16];
  undefined1 auVar5 [16];
  undefined1 auVar6 [16];
  ulonglong uVar7;
  ulonglong uVar8;
  double dVar9;
  undefined1 auVar10 [16];
  undefined1 auVar11 [16];
  undefined1 in_ZMM0 [64];
  double dVar12;
  double dVar13;
  double dVar14;
  undefined1 auVar15 [16];
  double dVar16;
  undefined1 auVar17 [16];
  undefined1 auVar18 [16];
  undefined1 auVar19 [16];
  double dVar20;
  
  dVar9 = in_ZMM0._0_8_;
  auVar10 = in_ZMM0._0_16_;
  if (DAT_140073fbc == 0) {
    if ((double)((ulonglong)dVar9 & (ulonglong)DAT_140065850) == DAT_140065850) {
      if (dVar9 == DAT_140065850) {
        return dVar9;
      }
      if (dVar9 != DAT_140065840) {
        return (double)((ulonglong)dVar9 | _DAT_140065870);
      }
    }
    else {
      dVar20 = (double)(int)(((ulonglong)dVar9 >> 0x34) - _DAT_140065880);
      if (0.0 < dVar9) {
        dVar13 = (double)((ulonglong)dVar9 & (ulonglong)DAT_1400658a0);
        dVar12 = dVar9;
        if (dVar20 == DAT_1400659c0) {
          dVar20 = (double)((ulonglong)dVar13 | (ulonglong)DAT_140065930) - DAT_140065930;
          dVar12 = (double)((ulonglong)dVar20 & (ulonglong)DAT_1400658a0);
          dVar20 = (double)(int)((uint)((ulonglong)dVar20 >> 0x34) - _DAT_1400659d0);
          dVar13 = dVar12;
        }
        uVar7 = ((ulonglong)dVar12 & _DAT_1400658b0) + ((ulonglong)dVar12 & _DAT_1400658c0) * 2;
        if ((double)((ulonglong)(dVar9 - DAT_140065930) & _DAT_140065a20) < DAT_1400659e0) {
          dVar9 = dVar9 - DAT_140065930;
          dVar20 = dVar9 / (DAT_140065920 + dVar9);
          dVar12 = dVar20 + dVar20;
          dVar13 = dVar12 * dVar12;
          dVar14 = dVar13 * dVar12;
          dVar16 = (double)((ulonglong)dVar9 & (ulonglong)DAT_140065a70);
          dVar9 = (((DAT_140065a40 * dVar13 + DAT_140065a30) * dVar14 +
                   (DAT_140065a60 * dVar13 + DAT_140065a50) * dVar14 * dVar14 * dVar12) -
                  dVar9 * dVar20) + (dVar9 - dVar16);
          return dVar16 * DAT_1400658f0 + dVar9 * DAT_1400658f0 + dVar9 * DAT_1400658e0 +
                 dVar16 * DAT_1400658e0;
        }
        uVar8 = uVar7 >> 0x2c;
        dVar12 = ((double)(uVar7 | (ulonglong)DAT_140065940) -
                 (double)((ulonglong)dVar13 | (ulonglong)DAT_140065940)) *
                 *(double *)(&DAT_14005fe10 + uVar8 * 8);
        dVar9 = dVar12 * dVar12;
        return *(double *)(&DAT_140065a90 + uVar8 * 8) + DAT_140065900 * dVar20 +
               *(double *)(&DAT_1400662a0 + uVar8 * 8) +
               (DAT_140065910 * dVar20 -
               ((DAT_140065980 * dVar12 + _DAT_140065970) * dVar9 + dVar12 +
               ((DAT_1400659b0 * dVar12 + DAT_1400659a0) * dVar12 + DAT_140065990) * dVar9 * dVar9)
               * DAT_1400658d0);
      }
      if (dVar9 == 0.0) {
        dVar9 = (double)FUN_1400519e0(dVar9,DAT_140065840,DAT_140065a80);
        return dVar9;
      }
    }
    dVar9 = (double)FUN_1400519e0(dVar9,DAT_140065860,DAT_140065a84);
    return dVar9;
  }
  auVar17 = vpsrlq_avx(auVar10,0x34);
  auVar1._8_8_ = _UNK_140065888;
  auVar1._0_8_ = _DAT_140065880;
  auVar17 = vpsubq_avx(auVar17,auVar1);
  auVar17 = vcvtdq2pd_avx(auVar17);
  dVar20 = auVar17._0_8_;
  auVar17._8_8_ = _UNK_140065858;
  auVar17._0_8_ = DAT_140065850;
  auVar17 = vpand_avx(auVar10,auVar17);
  if (auVar17._0_8_ == DAT_140065850) {
    if (dVar9 != DAT_140065850) {
      if (dVar9 == DAT_140065840) goto LAB_140051300;
      dVar9 = (double)FUN_1400519e0(dVar9,(ulonglong)dVar9 | _DAT_140065870,DAT_140065a88);
    }
    return dVar9;
  }
  if (0.0 < dVar9) {
    auVar17 = vpand_avx(auVar10,_DAT_1400658a0);
    if (dVar20 == DAT_1400659c0) {
      auVar10._8_8_ = _UNK_140065938;
      auVar10._0_8_ = DAT_140065930;
      auVar10 = vpor_avx(auVar17,auVar10);
      auVar15._8_8_ = 0;
      auVar15._0_8_ = auVar10._0_8_ - DAT_140065930;
      auVar17 = vpsrlq_avx(auVar15,0x34);
      auVar10 = vpand_avx(auVar15,_DAT_1400658a0);
      auVar18._4_12_ = _UNK_1400659d4;
      auVar18._0_4_ = _DAT_1400659d0;
      auVar17 = vpsubd_avx(auVar17,auVar18);
      auVar17 = vcvtdq2pd_avx(auVar17);
      dVar20 = auVar17._0_8_;
      auVar17 = auVar10;
    }
    auVar2._8_8_ = _UNK_1400658b8;
    auVar2._0_8_ = _DAT_1400658b0;
    auVar1 = vpand_avx(auVar10,auVar2);
    auVar3._8_8_ = _UNK_1400658c8;
    auVar3._0_8_ = _DAT_1400658c0;
    auVar18 = vpand_avx(auVar10,auVar3);
    auVar18 = vpsllq_avx(auVar18,1);
    auVar1 = vpaddq_avx(auVar18,auVar1);
    auVar19._8_8_ = 0;
    auVar19._0_8_ = dVar9 - DAT_140065930;
    auVar6._8_8_ = _UNK_140065a28;
    auVar6._0_8_ = _DAT_140065a20;
    auVar18 = vpand_avx(auVar19,auVar6);
    if (auVar18._0_8_ < DAT_1400659e0) {
      dVar13 = auVar10._0_8_ - DAT_140065930;
      dVar14 = dVar13 / (DAT_140065920 + dVar13);
      dVar9 = dVar14 + dVar14;
      dVar20 = dVar9 * dVar9;
      dVar12 = dVar20 * dVar9;
      auVar11._8_8_ = 0;
      auVar11._0_8_ = dVar13;
      auVar10 = vpand_avx(auVar11,_DAT_140065a70);
      dVar16 = auVar10._0_8_;
      dVar9 = (((dVar20 * DAT_140065a40 + DAT_140065a30) * dVar12 +
               (dVar20 * DAT_140065a60 + DAT_140065a50) * dVar12 * dVar12 * dVar9) - dVar13 * dVar14
              ) + (dVar13 - dVar16);
      return dVar16 * DAT_1400658f0 + dVar9 * DAT_1400658f0 + dVar9 * DAT_1400658e0 +
             dVar16 * DAT_1400658e0;
    }
    uVar7 = auVar1._0_8_ >> 0x2c;
    auVar4._8_8_ = _UNK_140065948;
    auVar4._0_8_ = DAT_140065940;
    auVar10 = vpor_avx(auVar17,auVar4);
    auVar5._8_8_ = _UNK_140065948;
    auVar5._0_8_ = DAT_140065940;
    auVar17 = vpor_avx(auVar1,auVar5);
    dVar9 = (auVar17._0_8_ - auVar10._0_8_) * *(double *)(&DAT_14005fe10 + uVar7 * 8);
    dVar12 = dVar9 * dVar9;
    return dVar20 * DAT_140065900 + *(double *)(&DAT_140065a90 + uVar7 * 8) +
           *(double *)(&DAT_1400662a0 + uVar7 * 8) +
           (dVar20 * DAT_140065910 -
           ((dVar9 * (dVar9 * DAT_1400659b0 + DAT_1400659a0) + DAT_140065990) * dVar12 * dVar12 +
           (dVar9 * DAT_140065980 + DAT_140065940) * dVar12 + dVar9) * DAT_1400658d0);
  }
  if (dVar9 == 0.0) {
    dVar9 = (double)FUN_1400519e0(dVar9,DAT_140065840,DAT_140065a80);
    return dVar9;
  }
LAB_140051300:
  dVar9 = (double)FUN_1400519e0(dVar9,DAT_140065860,DAT_140065a84);
  return dVar9;
}

