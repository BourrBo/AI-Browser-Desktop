// FUN_140051cc0 @ 140051cc0

undefined1 (*) [16] FUN_140051cc0(undefined1 (*param_1) [16],uint param_2)

{
  ushort uVar1;
  uint uVar2;
  undefined1 (*pauVar3) [16];
  byte bVar4;
  int iVar5;
  char *pcVar6;
  char *pcVar7;
  uint uVar8;
  bool bVar9;
  bool bVar10;
  undefined1 auVar12 [16];
  undefined1 auVar13 [16];
  undefined1 auVar14 [16];
  undefined1 auVar15 [16];
  undefined1 in_XMM1 [16];
  undefined1 auVar19 [16];
  undefined1 auVar20 [16];
  char cVar11;
  char cVar16;
  char cVar17;
  char cVar18;
  
  pauVar3 = (undefined1 (*) [16])0x0;
  if (param_2 == 0) {
    pcVar6 = (char *)((ulonglong)param_1 & 0xfffffffffffffff0);
    auVar12[0] = -(*pcVar6 == '\0');
    auVar12[1] = -(pcVar6[1] == '\0');
    auVar12[2] = -(pcVar6[2] == '\0');
    auVar12[3] = -(pcVar6[3] == '\0');
    auVar12[4] = -(pcVar6[4] == '\0');
    auVar12[5] = -(pcVar6[5] == '\0');
    auVar12[6] = -(pcVar6[6] == '\0');
    auVar12[7] = -(pcVar6[7] == '\0');
    auVar12[8] = -(pcVar6[8] == '\0');
    auVar12[9] = -(pcVar6[9] == '\0');
    auVar12[10] = -(pcVar6[10] == '\0');
    auVar12[0xb] = -(pcVar6[0xb] == '\0');
    auVar12[0xc] = -(pcVar6[0xc] == '\0');
    auVar12[0xd] = -(pcVar6[0xd] == '\0');
    auVar12[0xe] = -(pcVar6[0xe] == '\0');
    auVar12[0xf] = -(pcVar6[0xf] == '\0');
    uVar2 = (uint)(ushort)((ushort)(SUB161(auVar12 >> 7,0) & 1) |
                           (ushort)(SUB161(auVar12 >> 0xf,0) & 1) << 1 |
                           (ushort)(SUB161(auVar12 >> 0x17,0) & 1) << 2 |
                           (ushort)(SUB161(auVar12 >> 0x1f,0) & 1) << 3 |
                           (ushort)(SUB161(auVar12 >> 0x27,0) & 1) << 4 |
                           (ushort)(SUB161(auVar12 >> 0x2f,0) & 1) << 5 |
                           (ushort)(SUB161(auVar12 >> 0x37,0) & 1) << 6 |
                           (ushort)(SUB161(auVar12 >> 0x3f,0) & 1) << 7 |
                           (ushort)(SUB161(auVar12 >> 0x47,0) & 1) << 8 |
                           (ushort)(SUB161(auVar12 >> 0x4f,0) & 1) << 9 |
                           (ushort)(SUB161(auVar12 >> 0x57,0) & 1) << 10 |
                           (ushort)(SUB161(auVar12 >> 0x5f,0) & 1) << 0xb |
                           (ushort)(SUB161(auVar12 >> 0x67,0) & 1) << 0xc |
                           (ushort)(SUB161(auVar12 >> 0x6f,0) & 1) << 0xd |
                           (ushort)(SUB161(auVar12 >> 0x77,0) & 1) << 0xe |
                          (ushort)(auVar12[0xf] >> 7) << 0xf) & -1 << ((byte)param_1 & 0xf);
    pcVar7 = pcVar6;
    if (uVar2 == 0) {
      do {
        pcVar6 = pcVar7 + 0x10;
        auVar13[0] = -(*pcVar6 == '\0');
        auVar13[1] = -(pcVar7[0x11] == '\0');
        auVar13[2] = -(pcVar7[0x12] == '\0');
        auVar13[3] = -(pcVar7[0x13] == '\0');
        auVar13[4] = -(pcVar7[0x14] == '\0');
        auVar13[5] = -(pcVar7[0x15] == '\0');
        auVar13[6] = -(pcVar7[0x16] == '\0');
        auVar13[7] = -(pcVar7[0x17] == '\0');
        auVar13[8] = -(pcVar7[0x18] == '\0');
        auVar13[9] = -(pcVar7[0x19] == '\0');
        auVar13[10] = -(pcVar7[0x1a] == '\0');
        auVar13[0xb] = -(pcVar7[0x1b] == '\0');
        auVar13[0xc] = -(pcVar7[0x1c] == '\0');
        auVar13[0xd] = -(pcVar7[0x1d] == '\0');
        auVar13[0xe] = -(pcVar7[0x1e] == '\0');
        auVar13[0xf] = -(pcVar7[0x1f] == '\0');
        uVar1 = (ushort)(SUB161(auVar13 >> 7,0) & 1) | (ushort)(SUB161(auVar13 >> 0xf,0) & 1) << 1 |
                (ushort)(SUB161(auVar13 >> 0x17,0) & 1) << 2 |
                (ushort)(SUB161(auVar13 >> 0x1f,0) & 1) << 3 |
                (ushort)(SUB161(auVar13 >> 0x27,0) & 1) << 4 |
                (ushort)(SUB161(auVar13 >> 0x2f,0) & 1) << 5 |
                (ushort)(SUB161(auVar13 >> 0x37,0) & 1) << 6 |
                (ushort)(SUB161(auVar13 >> 0x3f,0) & 1) << 7 |
                (ushort)(SUB161(auVar13 >> 0x47,0) & 1) << 8 |
                (ushort)(SUB161(auVar13 >> 0x4f,0) & 1) << 9 |
                (ushort)(SUB161(auVar13 >> 0x57,0) & 1) << 10 |
                (ushort)(SUB161(auVar13 >> 0x5f,0) & 1) << 0xb |
                (ushort)(SUB161(auVar13 >> 0x67,0) & 1) << 0xc |
                (ushort)(SUB161(auVar13 >> 0x6f,0) & 1) << 0xd |
                (ushort)(SUB161(auVar13 >> 0x77,0) & 1) << 0xe | (ushort)(auVar13[0xf] >> 7) << 0xf;
        uVar2 = (uint)uVar1;
        pcVar7 = pcVar6;
      } while (uVar1 == 0);
    }
    uVar8 = 0;
    if (uVar2 != 0) {
      for (; (uVar2 >> uVar8 & 1) == 0; uVar8 = uVar8 + 1) {
      }
    }
    pauVar3 = (undefined1 (*) [16])(pcVar6 + uVar8);
  }
  else if (DAT_140071368 < 2) {
    pcVar6 = (char *)((ulonglong)param_1 & 0xfffffffffffffff0);
    bVar4 = (byte)param_1 & 0xf;
    auVar19 = pshuflw(in_XMM1,ZEXT416((param_2 & 0xff) << 8 | param_2 & 0xff),0);
    auVar14[0] = -(*pcVar6 == '\0');
    auVar14[1] = -(pcVar6[1] == '\0');
    auVar14[2] = -(pcVar6[2] == '\0');
    auVar14[3] = -(pcVar6[3] == '\0');
    auVar14[4] = -(pcVar6[4] == '\0');
    auVar14[5] = -(pcVar6[5] == '\0');
    auVar14[6] = -(pcVar6[6] == '\0');
    auVar14[7] = -(pcVar6[7] == '\0');
    auVar14[8] = -(pcVar6[8] == '\0');
    auVar14[9] = -(pcVar6[9] == '\0');
    auVar14[10] = -(pcVar6[10] == '\0');
    auVar14[0xb] = -(pcVar6[0xb] == '\0');
    auVar14[0xc] = -(pcVar6[0xc] == '\0');
    auVar14[0xd] = -(pcVar6[0xd] == '\0');
    auVar14[0xe] = -(pcVar6[0xe] == '\0');
    auVar14[0xf] = -(pcVar6[0xf] == '\0');
    cVar11 = auVar19[0];
    auVar15[0] = -(cVar11 == *pcVar6);
    cVar16 = auVar19[1];
    auVar15[1] = -(cVar16 == pcVar6[1]);
    cVar17 = auVar19[2];
    auVar15[2] = -(cVar17 == pcVar6[2]);
    cVar18 = auVar19[3];
    auVar15[3] = -(cVar18 == pcVar6[3]);
    auVar15[4] = -(cVar11 == pcVar6[4]);
    auVar15[5] = -(cVar16 == pcVar6[5]);
    auVar15[6] = -(cVar17 == pcVar6[6]);
    auVar15[7] = -(cVar18 == pcVar6[7]);
    auVar15[8] = -(cVar11 == pcVar6[8]);
    auVar15[9] = -(cVar16 == pcVar6[9]);
    auVar15[10] = -(cVar17 == pcVar6[10]);
    auVar15[0xb] = -(cVar18 == pcVar6[0xb]);
    auVar15[0xc] = -(cVar11 == pcVar6[0xc]);
    auVar15[0xd] = -(cVar16 == pcVar6[0xd]);
    auVar15[0xe] = -(cVar17 == pcVar6[0xe]);
    auVar15[0xf] = -(cVar18 == pcVar6[0xf]);
    uVar2 = (uint)(ushort)((ushort)(SUB161(auVar15 >> 7,0) & 1) |
                           (ushort)(SUB161(auVar15 >> 0xf,0) & 1) << 1 |
                           (ushort)(SUB161(auVar15 >> 0x17,0) & 1) << 2 |
                           (ushort)(SUB161(auVar15 >> 0x1f,0) & 1) << 3 |
                           (ushort)(SUB161(auVar15 >> 0x27,0) & 1) << 4 |
                           (ushort)(SUB161(auVar15 >> 0x2f,0) & 1) << 5 |
                           (ushort)(SUB161(auVar15 >> 0x37,0) & 1) << 6 |
                           (ushort)(SUB161(auVar15 >> 0x3f,0) & 1) << 7 |
                           (ushort)(SUB161(auVar15 >> 0x47,0) & 1) << 8 |
                           (ushort)(SUB161(auVar15 >> 0x4f,0) & 1) << 9 |
                           (ushort)(SUB161(auVar15 >> 0x57,0) & 1) << 10 |
                           (ushort)(SUB161(auVar15 >> 0x5f,0) & 1) << 0xb |
                           (ushort)(SUB161(auVar15 >> 0x67,0) & 1) << 0xc |
                           (ushort)(SUB161(auVar15 >> 0x6f,0) & 1) << 0xd |
                           (ushort)(SUB161(auVar15 >> 0x77,0) & 1) << 0xe |
                          (ushort)(auVar15[0xf] >> 7) << 0xf) & -1 << bVar4;
    uVar8 = (uint)(ushort)((ushort)(SUB161(auVar14 >> 7,0) & 1) |
                           (ushort)(SUB161(auVar14 >> 0xf,0) & 1) << 1 |
                           (ushort)(SUB161(auVar14 >> 0x17,0) & 1) << 2 |
                           (ushort)(SUB161(auVar14 >> 0x1f,0) & 1) << 3 |
                           (ushort)(SUB161(auVar14 >> 0x27,0) & 1) << 4 |
                           (ushort)(SUB161(auVar14 >> 0x2f,0) & 1) << 5 |
                           (ushort)(SUB161(auVar14 >> 0x37,0) & 1) << 6 |
                           (ushort)(SUB161(auVar14 >> 0x3f,0) & 1) << 7 |
                           (ushort)(SUB161(auVar14 >> 0x47,0) & 1) << 8 |
                           (ushort)(SUB161(auVar14 >> 0x4f,0) & 1) << 9 |
                           (ushort)(SUB161(auVar14 >> 0x57,0) & 1) << 10 |
                           (ushort)(SUB161(auVar14 >> 0x5f,0) & 1) << 0xb |
                           (ushort)(SUB161(auVar14 >> 0x67,0) & 1) << 0xc |
                           (ushort)(SUB161(auVar14 >> 0x6f,0) & 1) << 0xd |
                           (ushort)(SUB161(auVar14 >> 0x77,0) & 1) << 0xe |
                          (ushort)(auVar14[0xf] >> 7) << 0xf) & -1 << bVar4;
    pcVar7 = pcVar6;
    if (uVar8 == 0) {
      do {
        uVar8 = 0x1f;
        if (uVar2 != 0) {
          for (; uVar2 >> uVar8 == 0; uVar8 = uVar8 - 1) {
          }
        }
        if (uVar2 != 0) {
          pauVar3 = (undefined1 (*) [16])(pcVar7 + uVar8);
        }
        pcVar6 = pcVar7 + 0x10;
        auVar20[0] = -(*pcVar6 == '\0');
        auVar20[1] = -(pcVar7[0x11] == '\0');
        auVar20[2] = -(pcVar7[0x12] == '\0');
        auVar20[3] = -(pcVar7[0x13] == '\0');
        auVar20[4] = -(pcVar7[0x14] == '\0');
        auVar20[5] = -(pcVar7[0x15] == '\0');
        auVar20[6] = -(pcVar7[0x16] == '\0');
        auVar20[7] = -(pcVar7[0x17] == '\0');
        auVar20[8] = -(pcVar7[0x18] == '\0');
        auVar20[9] = -(pcVar7[0x19] == '\0');
        auVar20[10] = -(pcVar7[0x1a] == '\0');
        auVar20[0xb] = -(pcVar7[0x1b] == '\0');
        auVar20[0xc] = -(pcVar7[0x1c] == '\0');
        auVar20[0xd] = -(pcVar7[0x1d] == '\0');
        auVar20[0xe] = -(pcVar7[0x1e] == '\0');
        auVar20[0xf] = -(pcVar7[0x1f] == '\0');
        auVar19[0] = -(cVar11 == *pcVar6);
        auVar19[1] = -(cVar16 == pcVar7[0x11]);
        auVar19[2] = -(cVar17 == pcVar7[0x12]);
        auVar19[3] = -(cVar18 == pcVar7[0x13]);
        auVar19[4] = -(cVar11 == pcVar7[0x14]);
        auVar19[5] = -(cVar16 == pcVar7[0x15]);
        auVar19[6] = -(cVar17 == pcVar7[0x16]);
        auVar19[7] = -(cVar18 == pcVar7[0x17]);
        auVar19[8] = -(cVar11 == pcVar7[0x18]);
        auVar19[9] = -(cVar16 == pcVar7[0x19]);
        auVar19[10] = -(cVar17 == pcVar7[0x1a]);
        auVar19[0xb] = -(cVar18 == pcVar7[0x1b]);
        auVar19[0xc] = -(cVar11 == pcVar7[0x1c]);
        auVar19[0xd] = -(cVar16 == pcVar7[0x1d]);
        auVar19[0xe] = -(cVar17 == pcVar7[0x1e]);
        auVar19[0xf] = -(cVar18 == pcVar7[0x1f]);
        uVar1 = (ushort)(SUB161(auVar20 >> 7,0) & 1) | (ushort)(SUB161(auVar20 >> 0xf,0) & 1) << 1 |
                (ushort)(SUB161(auVar20 >> 0x17,0) & 1) << 2 |
                (ushort)(SUB161(auVar20 >> 0x1f,0) & 1) << 3 |
                (ushort)(SUB161(auVar20 >> 0x27,0) & 1) << 4 |
                (ushort)(SUB161(auVar20 >> 0x2f,0) & 1) << 5 |
                (ushort)(SUB161(auVar20 >> 0x37,0) & 1) << 6 |
                (ushort)(SUB161(auVar20 >> 0x3f,0) & 1) << 7 |
                (ushort)(SUB161(auVar20 >> 0x47,0) & 1) << 8 |
                (ushort)(SUB161(auVar20 >> 0x4f,0) & 1) << 9 |
                (ushort)(SUB161(auVar20 >> 0x57,0) & 1) << 10 |
                (ushort)(SUB161(auVar20 >> 0x5f,0) & 1) << 0xb |
                (ushort)(SUB161(auVar20 >> 0x67,0) & 1) << 0xc |
                (ushort)(SUB161(auVar20 >> 0x6f,0) & 1) << 0xd |
                (ushort)(SUB161(auVar20 >> 0x77,0) & 1) << 0xe | (ushort)(auVar20[0xf] >> 7) << 0xf;
        uVar8 = (uint)uVar1;
        uVar2 = (uint)(ushort)((ushort)(SUB161(auVar19 >> 7,0) & 1) |
                               (ushort)(SUB161(auVar19 >> 0xf,0) & 1) << 1 |
                               (ushort)(SUB161(auVar19 >> 0x17,0) & 1) << 2 |
                               (ushort)(SUB161(auVar19 >> 0x1f,0) & 1) << 3 |
                               (ushort)(SUB161(auVar19 >> 0x27,0) & 1) << 4 |
                               (ushort)(SUB161(auVar19 >> 0x2f,0) & 1) << 5 |
                               (ushort)(SUB161(auVar19 >> 0x37,0) & 1) << 6 |
                               (ushort)(SUB161(auVar19 >> 0x3f,0) & 1) << 7 |
                               (ushort)(SUB161(auVar19 >> 0x47,0) & 1) << 8 |
                               (ushort)(SUB161(auVar19 >> 0x4f,0) & 1) << 9 |
                               (ushort)(SUB161(auVar19 >> 0x57,0) & 1) << 10 |
                               (ushort)(SUB161(auVar19 >> 0x5f,0) & 1) << 0xb |
                               (ushort)(SUB161(auVar19 >> 0x67,0) & 1) << 0xc |
                               (ushort)(SUB161(auVar19 >> 0x6f,0) & 1) << 0xd |
                               (ushort)(SUB161(auVar19 >> 0x77,0) & 1) << 0xe |
                              (ushort)(auVar19[0xf] >> 7) << 0xf);
        pcVar7 = pcVar6;
      } while (uVar1 == 0);
    }
    uVar2 = uVar2 & (-uVar8 & uVar8) - 1;
    uVar8 = 0x1f;
    if (uVar2 != 0) {
      for (; uVar2 >> uVar8 == 0; uVar8 = uVar8 - 1) {
      }
    }
    if (uVar2 != 0) {
      pauVar3 = (undefined1 (*) [16])(pcVar6 + uVar8);
    }
  }
  else {
    for (; bVar9 = false, ((ulonglong)param_1 & 0xf) != 0;
        param_1 = (undefined1 (*) [16])(*param_1 + 1)) {
      if ((int)(char)(*param_1)[0] == param_2) {
        pauVar3 = param_1;
      }
      if ((*param_1)[0] == '\0') {
        return pauVar3;
      }
    }
    bVar10 = true;
    while( true ) {
      iVar5 = pcmpistri(ZEXT416(param_2 & 0xff),*param_1,0x40);
      if (bVar9) {
        pauVar3 = (undefined1 (*) [16])(*param_1 + iVar5);
        bVar10 = pauVar3 == (undefined1 (*) [16])0x0;
        pcmpistri(ZEXT416(param_2 & 0xff),*param_1,0x40);
      }
      if (bVar10) break;
      bVar9 = (undefined1 (*) [16])0xffffffffffffffef < param_1;
      param_1 = param_1 + 1;
      bVar10 = param_1 == (undefined1 (*) [16])0x0;
    }
  }
  return pauVar3;
}

