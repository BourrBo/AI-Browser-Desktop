// _Getcat @ 14000add8

/* Library Function - Single Match
    public: static unsigned __int64 __cdecl std::codecvt<char,char,struct _Mbstatet>::_Getcat(class
   std::locale::facet const * __ptr64 * __ptr64,class std::locale const * __ptr64)
   
   Library: Visual Studio 2019 Release */

__uint64 __cdecl std::codecvt<char,char,_Mbstatet>::_Getcat(facet **param_1,locale *param_2)

{
  longlong lVar1;
  facet *pfVar2;
  char *pcVar3;
  bool bVar4;
  _Locinfo local_78 [112];
  
  bVar4 = false;
  if ((param_1 != (facet **)0x0) && (*param_1 == (facet *)0x0)) {
    pfVar2 = (facet *)FUN_140026798(0x10);
    if (pfVar2 == (facet *)0x0) {
      pfVar2 = (facet *)0x0;
    }
    else {
      lVar1 = *(longlong *)(param_2 + 8);
      if (lVar1 == 0) {
        pcVar3 = "";
      }
      else {
        pcVar3 = *(char **)(lVar1 + 0x28);
        if (pcVar3 == (char *)0x0) {
          pcVar3 = (char *)(lVar1 + 0x30);
        }
      }
      _Locinfo::_Locinfo(local_78,pcVar3);
      bVar4 = true;
      *(undefined4 *)(pfVar2 + 8) = 0;
      *(undefined ***)pfVar2 = vftable;
    }
    *param_1 = pfVar2;
    if (bVar4) {
      _Locinfo::~_Locinfo(local_78);
    }
  }
  return 2;
}

