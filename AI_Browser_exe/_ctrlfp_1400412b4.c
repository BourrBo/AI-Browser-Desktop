// _ctrlfp @ 1400412b4

/* Library Function - Single Match
    _ctrlfp
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

uint _ctrlfp(uint param_1,uint param_2)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = _get_fpsr();
  uVar2 = (~param_2 | 0xffff807f) & uVar1 | param_1 & param_2;
  if ((DAT_140071710 == '\0') || ((uVar2 & 0x40) == 0)) {
    FUN_14004cec0(uVar2 & 0xffffffbf);
  }
  else {
    FUN_14004cec0(uVar2);
  }
  return uVar1;
}

