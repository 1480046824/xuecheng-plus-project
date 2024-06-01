package com.xuecheng.base.valid.group;

import javax.validation.GroupSequence;

@GroupSequence(value = {
        UpdateGroup.ValidateSequence.Validate1.class,
        UpdateGroup.ValidateSequence.Validate2.class,
        UpdateGroup.ValidateSequence.Validate3.class,
        UpdateGroup.ValidateSequence.Validate4.class,
        UpdateGroup.ValidateSequence.Default.class,
})
public interface UpdateGroup {
    /**
     * 校验顺序
     * <p>检验类别：
     *      com.yq.luckdraw.controller.PrizeController#updatePrize(com.yq.luckdraw.pojo.dto.PrizeDto)
     * </p>
     */
    interface ValidateSequence {
        interface Validate1 {
        }

        interface Validate2 {
        }

        interface Validate3 {
        }

        interface Validate4 {
        }

        interface Default {
        }
    }

    /**
     *<p>检验类别：
     *</p>
     */
    @GroupSequence(value = {
            infoValid1.Sequence.Validate1.class,
            infoValid1.Sequence.Validate2.class,
            infoValid1.Sequence.Validate3.class,
            infoValid1.Sequence.Validate4.class,
            infoValid1.Sequence.Validate5.class,
    })
    interface infoValid1 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }

            interface Validate5 {
            }

        }
    }

    /**
     */
    @GroupSequence(value = {
            infoValid2.Sequence.Validate1.class,
            infoValid2.Sequence.Validate2.class,
            infoValid2.Sequence.Validate3.class,
            infoValid2.Sequence.Validate4.class,
            infoValid2.Sequence.Validate5.class,
    })
    interface infoValid2 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }

            interface Validate5 {
            }

        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            infoValid3.Sequence.Validate1.class,
            infoValid3.Sequence.Validate2.class,
            infoValid3.Sequence.Validate3.class,
            infoValid3.Sequence.Validate4.class,
            infoValid3.Sequence.Validate5.class,
    })
    interface infoValid3 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }

            interface Validate5 {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            infoValid4.Sequence.Validate1.class,
            infoValid4.Sequence.Validate2.class,
            infoValid4.Sequence.Validate3.class,
            infoValid4.Sequence.Validate4.class,
            infoValid4.Sequence.Validate5.class,
    })
    interface infoValid4 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }

            interface Validate5 {
            }
        }
    }

    /**
     *
     */
    @GroupSequence(value = {
            infoValid5.Sequence.Validate1.class,
            infoValid5.Sequence.Validate2.class,
            infoValid5.Sequence.Validate3.class,
            infoValid5.Sequence.Validate4.class,
            infoValid5.Sequence.Validate5.class,
    })
    interface infoValid5 {
        interface Sequence {
            interface Validate1 {
            }

            interface Validate2 {
            }

            interface Validate3 {
            }
            interface Validate4 {
            }
            interface Validate5 {
            }
        }
    }


}
